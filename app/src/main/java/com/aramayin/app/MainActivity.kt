package com.aramayin.app

import android.app.AlertDialog
import android.content.DialogInterface
import android.content.Intent
import android.content.SharedPreferences
import android.graphics.Color
import android.graphics.Typeface
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.widget.ScrollView

class MainActivity : AppCompatActivity() {
    lateinit var content: LinearLayout
    lateinit var altBar: LinearLayout
    lateinit var prefs: SharedPreferences
    var favs = mutableSetOf<String>()
    var beyaz = arrayListOf(
        "Demirdöküm|0850 222 18 33",
        "Arçelik|0850 210 08 88",
        "Bosch|0850 250 08 88",
        "Vestel|0850 222 41 23",
        "Baymak|0850 250 18 88",
        "Beko|0850 210 08 88",
        "LG|0850 222 54 54",
        "Samsung|0850 222 07 26"
    )
    var kara = arrayListOf<String>()

    fun numaraFormatla(n: String): String {
    val t = n.filter { it.isDigit() }
    if (t.length != 11) return n
    return t.substring(0,4) + " " + t.substring(4,7) + " " + t.substring(7,9) + " " + t.substring(9,11)
}
    var bilinmeyen = arrayListOf<String>()
    fun gizlilikEkrani() {
    val scroll = ScrollView(this)
    val kutu = LinearLayout(this)
    kutu.orientation = LinearLayout.VERTICAL
    kutu.setPadding(48, 48, 48, 48)
    scroll.addView(kutu)

    val baslik = TextView(this)
    baslik.text = "Aramayın'a Hoş Geldiniz"
    baslik.textSize = 24f
    baslik.setTypeface(null, Typeface.BOLD)
    kutu.addView(baslik)

    val yazi = TextView(this)
    yazi.text = "\nUygulamanın çalışması için şu izinler gerekir:\n\n" +
        "• Arama tarama rolü: Gelen aramayı kontrol edip engelleyebilmek için\n" +
        "• Diğer uygulamaların üzerinde gösterme: Arama sırasında uyarı gösterebilmek için\n" +
        "• Bildirim: Bilinmeyen arama geldiğinde haber vermek için\n\n" +
        "Bu izinleri vermezseniz uygulama düzgün çalışmaz; aramalar kontrol edilemez ve engelleme yapılamaz.\n\n" +
        "Numaralarınız ve listeleriniz sadece telefonunuzda saklanır, hiçbir sunucuya gönderilmez."
    yazi.textSize = 16f
    kutu.addView(yazi)

    val onay = CheckBox(this)
    onay.text = "Okudum, kabul ediyorum"
    onay.textSize = 16f
    kutu.addView(onay)

    val kabul = Button(this)
    kabul.text = "Kabul Ediyorum"
    kabul.isEnabled = false
    kabul.setOnClickListener {
        prefs.edit().putBoolean("gizlilikKabul", true).apply()
        recreate()
    }
    kutu.addView(kabul)

    onay.setOnCheckedChangeListener { _, secili ->
        kabul.isEnabled = secili
    }

    val cik = Button(this)
    cik.text = "Kabul Etmiyorum"
    cik.setOnClickListener { finish() }
    kutu.addView(cik)

    setContentView(scroll)
}
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        prefs = getSharedPreferences("aramayin", MODE_PRIVATE)
        if (!prefs.getBoolean("gizlilikKabul", false)) {
    gizlilikEkrani()
    return
}
        favs = prefs.getStringSet("favs", mutableSetOf())!!.toMutableSet()
        val beyazKayitli = prefs.getStringSet("beyaz", null)
if(beyazKayitli != null) beyaz = ArrayList(beyazKayitli)

val karaKayitli = prefs.getStringSet("kara", null)
if(karaKayitli != null) kara = ArrayList(karaKayitli)
val rm = getSystemService(android.app.role.RoleManager::class.java)
if (rm.isRoleAvailable(android.app.role.RoleManager.ROLE_CALL_SCREENING) &&
    !rm.isRoleHeld(android.app.role.RoleManager.ROLE_CALL_SCREENING)) {
    startActivityForResult(
        rm.createRequestRoleIntent(android.app.role.RoleManager.ROLE_CALL_SCREENING), 42)
        }
        if (!android.provider.Settings.canDrawOverlays(this)) {
            startActivity(Intent(
                android.provider.Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                android.net.Uri.parse("package:$packageName")))
        }
        val bilinmeyenKayitli = prefs.getStringSet("bilinmeyen", null)
if(bilinmeyenKayitli != null) bilinmeyen = ArrayList(bilinmeyenKayitli)
        kaydet()
        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setBackgroundColor(Color.WHITE)
        val scroll = ScrollView(this)
content = LinearLayout(this)
content.orientation = LinearLayout.VERTICAL
content.setPadding(32,32,32,32)
scroll.addView(content)
altBar = LinearLayout(this)
altBar.orientation = LinearLayout.VERTICAL
altBar.setPadding(32,8,32,8)
root.addView(altBar)
root.addView(scroll, LinearLayout.LayoutParams(-1,0,1f))
        content.setPadding(32,32,32,32)
        val nav = LinearLayout(this)
        nav.orientation = LinearLayout.HORIZONTAL
        nav.setBackgroundColor(Color.parseColor("#F1F1F1"))
        val tabs = listOf("Ev","Beyaz","Kara","Favori","Belirsiz")
        for(t in tabs){
            val btn = Button(this)
            btn.text = t
            btn.textSize = 11f
            btn.setBackgroundColor(Color.TRANSPARENT)
            btn.setOnClickListener {
                if(t=="Ev") showHome()
                if(t=="Beyaz") showBeyaz()
                if(t=="Kara") showKara()
                if(t=="Favori") showFav()
                if(t=="Belirsiz") showBilinmeyen()
            }
            nav.addView(btn, LinearLayout.LayoutParams(0,-2,1f))
        }
        root.addView(nav)
        setContentView(root)
        showHome()
    }
    fun kaydet(){
    prefs.edit()
        .putStringSet("beyaz", beyaz.toSet())
        .putStringSet("kara", kara.toSet())
        .putStringSet("bilinmeyen", bilinmeyen.toSet())
        .putStringSet("favs", favs)
        .apply()
}
    fun normNo(s: String): String {
    val d=(if(s.contains("|")) numaraAl(s) else s).filter{it.isDigit()}
    return if (d.length > 10) d.takeLast(10) else d
}
fun kayitliListe(no: String, haric: String = ""): String? {
    val n = normNo(no)
    if (n.isEmpty()) return null
    if (haric != "Beyaz" && beyaz.any { normNo(it) == n }) return "Beyaz Liste"
    if (haric != "Kara" && kara.any { normNo(it) == n }) return "Kara Liste"
    if (haric != "Favori" && favs.any { normNo(it) == n }) return "Favoriler"
    return null
}
    fun clear(){ content.removeAllViews(); altBar.removeAllViews() }
    fun title(s:String){
        val t = TextView(this); t.text = s; t.textSize = 24f; t.setTypeface(null, Typeface.BOLD); content.addView(t)
    }
    fun text(s:String){
        val t = TextView(this); t.text = s; t.textSize = 16f; t.setPadding(0,12,0,12); content.addView(t)
    }
    fun btn(s:String, l:()->Unit){
        val b = Button(this); b.text = s; b.setOnClickListener{ l() }; content.addView(b)
    }
    fun card(s:String, bg:String){
        val t = TextView(this); t.text = s; t.textSize = 16f; t.setPadding(28,28,28,28); t.setBackgroundColor(Color.parseColor(bg))
        val p = LinearLayout.LayoutParams(-1,-2); p.setMargins(0,12,0,12); content.addView(t,p)
    }
    fun ara(numara:String){
        val i = Intent(Intent.ACTION_DIAL)
        i.data = Uri.parse("tel:" + numara.replace(" ",""))
        startActivity(i)
    }
    fun isimAl(s:String): String { return s.split("|").getOrElse(0){s} }
    fun numaraAl(s:String): String { return s.split("|").getOrElse(1){""} }

    fun silOnay(baslik:String, mesaj:String, onayla:()->Unit){
        val builder = AlertDialog.Builder(this)
        builder.setTitle(baslik)
        builder.setMessage(mesaj)
        builder.setPositiveButton("Evet, Sil", DialogInterface.OnClickListener { _, _ -> onayla() })
        builder.setNegativeButton("Vazgeç", null)
        builder.show()
    }

    fun firmaDialog(item:String){
        val isim = isimAl(item)
        val num = numaraAl(item)
        val builder = AlertDialog.Builder(this)
        builder.setTitle(isim)
        builder.setMessage(isim + "\nNumara: " + num + "\n\nNe yapmak istersin?")
        builder.setPositiveButton("📞 Ara", DialogInterface.OnClickListener { _, _ -> ara(num) })
        builder.setNeutralButton("⭐ Favorilere Ekle", DialogInterface.OnClickListener { _, _ ->
            favs.add(item)
            prefs.edit().putStringSet("favs", favs).apply()
            Toast.makeText(this, isim + " favorilere eklendi", Toast.LENGTH_SHORT).show()
        })
        builder.setNegativeButton("Kapat", null)
        builder.show()
    }

    // Satır: solda firma butonu, sağda küçük ❌
    fun satir(solYazi:String, solTik:()->Unit, silTik:()->Unit){
        val row = LinearLayout(this)
        row.orientation = LinearLayout.HORIZONTAL
        val bSol = Button(this)
        bSol.text = solYazi
        bSol.setOnClickListener { solTik() }
        row.addView(bSol, LinearLayout.LayoutParams(0,-2,1f))
        val bSil = Button(this)
        bSil.text = "❌"
        bSil.setOnClickListener { silTik() }
        row.addView(bSil, LinearLayout.LayoutParams(140,-2))
        content.addView(row)
    }
    fun belirsizSatir(yazi:String, waTik:()->Unit, karaTik:()->Unit, beyazTik:()->Unit, rehberTik:()->Unit, araTik:()->Unit){
    val ust = Button(this)
    ust.text = yazi
    ust.setOnClickListener { waTik() }
    content.addView(ust)
    val row = LinearLayout(this)
    row.orientation = LinearLayout.HORIZONTAL
    val ikonlar = listOf("⛔" to karaTik, "✅" to beyazTik, "👤" to rehberTik, "📞" to araTik)
    for((ikon,tik) in ikonlar){
        val b = Button(this)
        b.text = ikon
        b.setOnClickListener { tik() }
        row.addView(b, LinearLayout.LayoutParams(0,-2,1f))
    }
    content.addView(row)
}
 fun whatsappAc(numara:String){
    var n = numara.filter { it.isDigit() }
    if(n.startsWith("0")) n = "90" + n.drop(1)
    else if(n.length==10) n = "90" + n
    try{
        val i = android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse("https://wa.me/" + n))
        i.setPackage("com.whatsapp")
        startActivity(i)
    }catch(e:Exception){
        android.widget.Toast.makeText(this, "WhatsApp kullanmıyor", android.widget.Toast.LENGTH_LONG).show()
    }
}
fun rehbereEkle(numara:String){
    try{
        val i = android.content.Intent(android.content.Intent.ACTION_INSERT)
        i.type = android.provider.ContactsContract.Contacts.CONTENT_TYPE
        i.putExtra(android.provider.ContactsContract.Intents.Insert.PHONE, numara)
        startActivity(i)
    }catch(e:Exception){
        android.widget.Toast.makeText(this, "Rehber açılamadı", android.widget.Toast.LENGTH_LONG).show()
    }
}  
    fun showHome(){
        clear(); title("Aramayın!")
        text("Gelen aramalar renklere göre gösterilir:")
        card("KIRMIZI - Kara Liste / Şüpheli Arama - Engellenir", "#FFEBEE")
        card("SARI - Bilinmeyen Numara - Dikkatli ol, sarı uyarı", "#FFFDE7")
        card("YEŞİL - Beyaz Liste / Güvenli - Servis, kargo, favoriler", "#E8F5E9")
        btn("Beyaz Listeyi Gör"){ showBeyaz() }
        btn("Kara Listeyi Gör"){ showKara() }
        val gorulmemis = prefs.getInt("gorulmemisBilinmeyen", 0)
btn(if (gorulmemis > 0) "🔴 Bilinmeyen Numaraları Gör ($gorulmemis yeni)" else "Bilinmeyen Numaraları Gör"){ showBilinmeyen() }
        btn("Favorilerimi Gör"){ showFav() }
                val bugunStr = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US).format(java.util.Date())
val ayniGun = prefs.getString("bugunTarih", "") == bugunStr
val kisiSayi = if (ayniGun) prefs.getStringSet("bugunKisiler", emptySet())!!.size else 0
val cagriSayi = if (ayniGun) prefs.getInt("bugunCagri", 0) else 0
card("Bugün rehberinde olmayan\n$kisiSayi kişiden $cagriSayi çağrı aldın", "#FFFDE7")
        btn("🚨 112 Acil Ara"){ ara("112") }
        card("GÜNÜN UYARISI\nResmi numaralar dahil kimseye şifre, güvenlik kodu, onay kodu, banka şifrenizi, kart şifrenizi vermeyin!", "#E8F5E9")
    }
fun formatNo(no: String): String {
    val s = no.filter { it.isDigit() }
    return if (s.length == 11)
        s.substring(0,4) + " " + s.substring(4,7) + " " + s.substring(7,9) + " " + s.substring(9,11)
    else no
}
    fun showBeyaz(){
        clear(); title("Beyaz Liste")
        text("Güvenli firmalar. Tıkla, ara. Silmek için sağdaki ❌ ye bas:")
        val listeKutu = LinearLayout(this)
listeKutu.orientation = LinearLayout.VERTICAL
content.addView(listeKutu)
fun doldur(filtre: String){
    listeKutu.removeAllViews()
    val eski = content
    content = listeKutu
    val sirali = beyaz.filter { it.contains(filtre, true) }
        .sortedBy { isimAl(it).lowercase() }
    for(f in sirali){
        satir(isimAl(f) + "\n" + formatNo(numaraAl(f)),{ firmaDialog(f) }, {
            silOnay("Silinsin mi?", isimAl(f) + " beyaz listeden silinsin mi?"){
                beyaz.remove(f); kaydet(); showBeyaz()
            }
        })
    }
    if(sirali.isEmpty()) text("Sonuç bulunamadı.")
    content = eski
}
doldur("")
    val arama = EditText(this)
arama.hint = "🔍 Firma ara..."
arama.textSize = 18f
arama.addTextChangedListener(object : android.text.TextWatcher {
    override fun beforeTextChanged(s: CharSequence?, a: Int, b: Int, c: Int) {}
    override fun onTextChanged(s: CharSequence?, a: Int, b: Int, c: Int) {
        doldur(s.toString().trim())
    }
    override fun afterTextChanged(s: android.text.Editable?) {}
})
altBar.addView(arama)    
    val ekleBtn = Button(this)
ekleBtn.text = "➕ Yeni Firma Ekle"
ekleBtn.textSize = 18f
ekleBtn.setOnClickListener {
    val form = LinearLayout(this)
    form.orientation = LinearLayout.VERTICAL
    form.setPadding(48,24,48,8)
    val etIsim = EditText(this); etIsim.hint = "Firma Adı"; form.addView(etIsim)
    val etNum = EditText(this); etNum.hint = "Firma Numarası"; form.addView(etNum)
    AlertDialog.Builder(this)
        .setTitle("Yeni Firma Ekle")
        .setView(form)
        .setPositiveButton("Ekle") { _, _ ->
            val isim = etIsim.text.toString().trim()
            val num = formatNo(etNum.text.toString().trim())
            if(isim.isNotEmpty() && num.isNotEmpty()){
                val mevcutB = kayitliListe(num, "Beyaz")
 if (mevcutB != null) { Toast.makeText(this, "Bu numara zaten " + mevcutB + " listesinde", Toast.LENGTH_LONG).show() }
else {
    bilinmeyen.removeAll { normNo(it) == normNo(num) }
    beyaz.removeAll { normNo(it) == normNo(num) }  
    beyaz.add(isim + "|" + num); kaydet(); showBeyaz()
     } } else Toast.makeText(this, "İsim ve numara ikisini de yaz", Toast.LENGTH_SHORT).show()
        }
        .setNegativeButton("Vazgeç", null)
        .show()
}
altBar.addView(ekleBtn)
}

fun showKara(){
    clear(); title("Kara Liste")
    text("Bu numaralar engellenir ve Şüpheli Arama olarak gösterilir:")
val ekleBtn = Button(this)
ekleBtn.text = "+ Kara Listeye Ekle"
ekleBtn.textSize = 18f
ekleBtn.setOnClickListener {
    val form = LinearLayout(this)
    form.orientation = LinearLayout.VERTICAL
    form.setPadding(48,24,48,8)
    val etIsim = EditText(this); etIsim.hint = "İsim"; form.addView(etIsim)
    val etNum = EditText(this); etNum.hint = "Numara"; form.addView(etNum)
    AlertDialog.Builder(this)
        .setTitle("Kara Listeye Ekle")
        .setView(form)
        .setPositiveButton("Ekle") { _, _ ->
            val isim = etIsim.text.toString().trim()
            val num = formatNo(etNum.text.toString().trim())
            if(isim.isNotEmpty() && num.isNotEmpty()){
                val mevcutK = kayitliListe(num, "Kara")
                if (mevcutK != null) { Toast.makeText(this, "Bu numara zaten $mevcutK listesinde", Toast.LENGTH_LONG).show() }
                else {
                    bilinmeyen.removeAll { normNo(it) == normNo(num) }
                    kara.removeAll { normNo(it) == normNo(num) }
                    kara.add(isim + "|" + num); kaydet(); showKara()
                }
            } else Toast.makeText(this, "İsim ve numara ikisini de yaz", Toast.LENGTH_LONG).show()
        }
        .setNegativeButton("Vazgeç", null)
        .show()
}
content.addView(ekleBtn)
    val sirali = kara.sortedBy { numaraAl(it) }
    for(k in sirali){
        card(numaraAl(k) + " - " + isimAl(k), "#FFEBEE")
        btn("❌ Kara Listeden Çıkar"){
            silOnay("Kara Listeden Çıkarılsın mı?", numaraAl(k) + " artık engellenmeyecek. Emin misin?"){
                kara.remove(k)
                // Bilinmeyen'den gelen numara geri Bilinmeyen'e dönsün, silinmesin
                bilinmeyen.add(numaraAl(k))
                kaydet(); showKara()
            }
        }
    }
}
        
        fun showFav(){
        clear(); title("Favoriler - Acil Rehberim")
        text("Beyaz listeden eklediğin, kişileri tıklayıp arayabilirsin:")
        if(favs.isEmpty()) text("Henüz favori yok. Beyaz Listeden bir firmaya bas, Favorilere Ekle ye bas.")
        for(f in favs.sortedBy{ isimAl(it).lowercase() }){
    satir(isimAl(f) + "\n" + numaraAl(f),{ ara(numaraAl(f)) },{
        silOnay("Favorilerden Çıkarılsın mı?", isimAl(f) + " favorilerden silinsin mi?"){
            favs.remove(f)
            prefs.edit().putStringSet("favs", favs).apply()
            kaydet(); showFav()
        }
    })
}
    }

    fun showBilinmeyen(){
        prefs.edit().putInt("gorulmemisBilinmeyen", 0).apply()
getSystemService(android.app.NotificationManager::class.java).cancel(1001)
        clear(); title("Bilinmeyen Numaralar")
        text("Numarayı tıkla WhatsApp'da gör. Diğer seçenekler için butonları kullan:")
        for(n in bilinmeyen){
            belirsizSatir(
    "❓ Bilinmeyen\n" + n,
    { whatsappAc(n) },
    {
        kara.add("Engellenecek|" + numaraFormatla(n))
        bilinmeyen.remove(n)
        kaydet()
        Toast.makeText(this, n + " kara listeye eklendi", Toast.LENGTH_SHORT).show()
        showBilinmeyen()
    },
    {
    val girdi = android.widget.EditText(this)
    girdi.hint = "İsim yaz (boş bırakırsan Bilinmeyen)"
    android.app.AlertDialog.Builder(this)
        .setTitle("Beyaz Listeye Ekle")
        .setMessage(n)
        .setView(girdi)
        .setPositiveButton("Ekle") { _, _ ->
            val isim = girdi.text.toString().trim().ifEmpty { "Bilinmeyen" }
            beyaz.add(isim + "|" + numaraFormatla(n))
            bilinmeyen.remove(n)
            kaydet()
            Toast.makeText(this, isim + " beyaz listeye eklendi", Toast.LENGTH_SHORT).show()
            showBilinmeyen()
        }
        .setNegativeButton("Vazgeç", null)
        .show()
},
    { rehbereEkle(n) },
    { ara(n) }
)
        }
    }
}
