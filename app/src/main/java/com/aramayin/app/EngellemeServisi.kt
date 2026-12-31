package com.aramayin.app

import android.graphics.Color
import android.graphics.PixelFormat
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.provider.ContactsContract
import android.provider.Settings
import android.telecom.Call
import android.telecom.CallScreeningService
import android.view.Gravity
import android.view.WindowManager
import android.widget.TextView
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import androidx.core.app.NotificationCompat
class EngellemeServisi : CallScreeningService() {
    override fun onScreenCall(callDetails: Call.Details) {
        val numara = callDetails.handle?.schemeSpecificPart ?: ""
        val son10 = numara.filter { it.isDigit() }.takeLast(10)
        val rakamlar = numara.filter { it.isDigit() }
val kisaResmi = rakamlar.length == 3 && rakamlar.startsWith("1")
        val prefs = getSharedPreferences("aramayin", MODE_PRIVATE)
        val kara = prefs.getStringSet("kara", emptySet()) ?: emptySet()
        val beyaz = prefs.getStringSet("beyaz", emptySet()) ?: emptySet()

        fun eslesiyor(kume: Set<String>) = son10.isNotEmpty() && kume.any {
            it.substringAfter("|").filter { c -> c.isDigit() }.takeLast(10) == son10
        }

        val engelle = eslesiyor(kara) && !kisaResmi
        if (!engelle && son10.isNotEmpty() && !kisaResmi) {
            val beyazKayit = beyaz.firstOrNull {
                it.substringAfter("|").filter { c -> c.isDigit() }.takeLast(10) == son10
            }
            when {
                beyazKayit != null ->
                    bantGoster(beyazKayit.substringBefore("|") + " arıyor", Color.rgb(46, 125, 50))
                !rehberdeVar(numara) -> {
    bantGoster("Bilinmeyen arama: $numara", Color.rgb(230, 126, 34))
    val bilinmeyen = HashSet(prefs.getStringSet("bilinmeyen", emptySet()) ?: emptySet())
    bilinmeyen.add("Bilinmeyen|$numara")
    prefs.edit().putStringSet("bilinmeyen", bilinmeyen).apply()
    val yeniSayi = prefs.getInt("gorulmemisBilinmeyen", 0) + 1
prefs.edit().putInt("gorulmemisBilinmeyen", yeniSayi).apply()
bildirimGoster(yeniSayi)
val bugun = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US).format(java.util.Date())
if (prefs.getString("bugunTarih", "") != bugun) {
    prefs.edit().putString("bugunTarih", bugun)
        .putStringSet("bugunKisiler", emptySet())
        .putInt("bugunCagri", 0).apply()
}
val kisiler = prefs.getStringSet("bugunKisiler", emptySet())!!.toMutableSet()
kisiler.add(numara)
prefs.edit().putStringSet("bugunKisiler", kisiler)
    .putInt("bugunCagri", prefs.getInt("bugunCagri", 0) + 1).apply()
                }
            }
        }

        val cevap = CallResponse.Builder()
            .setDisallowCall(engelle)
            .setRejectCall(engelle)
            .setSkipCallLog(false)
            .setSkipNotification(engelle)
            .build()
        respondToCall(callDetails, cevap)
    }

    private fun rehberdeVar(numara: String): Boolean {
        return try {
            val uri = Uri.withAppendedPath(
                ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(numara))
            contentResolver.query(uri, arrayOf(ContactsContract.PhoneLookup.DISPLAY_NAME),
                null, null, null)?.use { it.moveToFirst() } ?: false
        } catch (e: Exception) { false }
    }
private fun bildirimGoster(sayi: Int) {
    val nm = getSystemService(NotificationManager::class.java)
    val kanal = NotificationChannel(
        "bilinmeyen", "Bilinmeyen Aramalar",
        NotificationManager.IMPORTANCE_DEFAULT
    )
    nm.createNotificationChannel(kanal)

    val intent = Intent(this, MainActivity::class.java)
    val pi = PendingIntent.getActivity(
        this, 0, intent,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )

    val bildirim = NotificationCompat.Builder(this, "bilinmeyen")
        .setSmallIcon(android.R.drawable.sym_call_incoming)
        .setContentTitle("Bilinmeyen arama")
        .setContentText("$sayi bilinmeyen arama alındı")
        .setNumber(sayi)
        .setContentIntent(pi)
        .setAutoCancel(true)
        .build()

    nm.notify(1001, bildirim)
}
    private fun bantGoster(yazi: String, renk: Int) {
        if (!Settings.canDrawOverlays(this)) return
        Handler(Looper.getMainLooper()).post {
            try {
                val wm = getSystemService(WINDOW_SERVICE) as WindowManager
                val tv = TextView(this).apply {
                    text = yazi
                    textSize = 20f
                    setTextColor(Color.WHITE)
                    setBackgroundColor(renk)
                    gravity = Gravity.CENTER
                    setPadding(32, 40, 32, 40)
                }
                val params = WindowManager.LayoutParams(
                    WindowManager.LayoutParams.MATCH_PARENT,
                    WindowManager.LayoutParams.WRAP_CONTENT,
                    WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                    WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                        WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE,
                    PixelFormat.TRANSLUCENT
                ).apply { gravity = Gravity.TOP; y = 120 }
                wm.addView(tv, params)
                Handler(Looper.getMainLooper()).postDelayed({
                    try { wm.removeView(tv) } catch (e: Exception) {}
                }, 8000)
            } catch (e: Exception) {}
        }
    }
}
