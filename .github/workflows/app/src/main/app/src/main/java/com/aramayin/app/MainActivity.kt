package com.aramayin.app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import android.widget.LinearLayout
import android.graphics.Color

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setBackgroundColor(Color.WHITE)
        layout.setPadding(40, 80, 40, 40)

        val baslik = TextView(this)
        baslik.text = "Aramayın!"
        baslik.textSize = 32f
        baslik.setTextColor(Color.BLACK)

        val alt = TextView(this)
        alt.text = "Türkiye için Beyaz Liste\n\n" +
                "✅ Yeşil: Güvenilir Firma\n" +
                "🟡 Sarı: Bilinmeyen Numara\n" +
                "🔴 Kırmızı: Spam / Dolandırıcı\n\n" +
                "Beyaz Liste: Demirdöküm, Arçelik, Bosch, Vestel, Baymak, ECA, Vaillant, Protherm, Viessmann, Buderus, Ferroli, İmmersgas, Samsung, LG, Beko, Siemens\n\n" +
                "A34 - Android 16 Demo Sürümü"
        alt.textSize = 16f
        alt.setTextColor(Color.DKGRAY)

        layout.addView(baslik)
        layout.addView(alt)
        setContentView(layout)
    }
}
