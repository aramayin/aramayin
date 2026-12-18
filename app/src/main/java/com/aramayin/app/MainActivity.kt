package com.aramayin.app

import android.app.AlertDialog
import android.content.DialogInterface
import android.content.SharedPreferences
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    lateinit var content: LinearLayout
    lateinit var prefs: SharedPreferences
    var favs = mutableSetOf<String>()
    var beyaz = arrayListOf("Demirdöküm","Arçelik","Bosch","Vestel","Baymak","Beko","LG","Samsung")
    var kara = arrayListOf("0850 123 45 67 - Şüpheli Arama","0850 999 88 77 - Şüpheli Arama")
    var bilinmeyen = arrayListOf("0532 111 22 33","0212 444 55 66")

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        prefs = getSharedPreferences("aramayin", MODE_PRIVATE)
        favs = prefs.getStringSet("favs", mutableSetOf())!!.toMutableSet()
        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setBackgroundColor(Color.WHITE)
        content = LinearLayout(this)
        content.orientation = LinearLayout.VERTICAL
        content.setPadding(32,32,32,32)
        root.addView(content, LinearLayout.LayoutParams(-1,0,1f))
        val nav = LinearLayout(this)
        nav.orientation = LinearLayout.HORIZONTAL
        nav.setBackgroundColor(Color.parseColor("#F1F1F1"))
        val tabs = listOf("Anasayfa","Beyaz Liste","Kara Liste","Favoriler","Bilinmeyen")
        for(t in tabs){
            val btn = Button(this)
            btn.text = t
            btn.textSize = 11f
            btn.setBackgroundColor(Color.TRANSPARENT)
            btn.setOnClickListener {
                if(t=="Anasayfa") showHome()
                if(t=="Beyaz Liste") showBeyaz()
                if(t=="Kara Liste") showKara()
                if(t=="Favoriler") showFav()
                if(t=="Bilinmeyen") showBilinmeyen()
            }
            nav.addView(btn, LinearLayout.LayoutParams(0,-2,1f))
        }
        root.addView(nav)
        setContentView(root)
        showHome()
    }

    fun clear(){ content.removeAllViews() }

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

    fun showHome(){
        clear(); title("Aramayın!")
        text("Gelen aramalar renklere göre gösterilir:")
        card("KIRMIZI - Kara Liste / Şüpheli Arama - Engellenir", "#FFEBEE")
        card("SARI - Bilinmeyen Numara - Dikkatli ol, sarı uyarı", "#FFFDE7")
        card("YEŞİL - Beyaz Liste / Güvenli - Servis, kargo, favoriler", "#E8F5E9")
        text("PRO SÜRÜM")
        text("Pro ile: Sınırsız engelleme, gelişmiş spam veritabanı, acil durum rehberi yedeği ve reklamsız kullanım.")
        btn("Favorilerimi Gör"){ showFav() }
        btn("Beyaz Listeyi Gör"){ showBeyaz() }
    }

    fun showBeyaz(){
        clear(); title("Beyaz Liste")
        text("Güvenli firmalar. Tıklayınca açılır:")
        for(f in beyaz){
            val b = Button(this); b.text = f
            b.setOnClickListener {
                val builder = AlertDialog.Builder(this)
                builder.setTitle(f)
                builder.setMessage(f + " güvenli listededir. Favorilere eklemek ister misin?")
                builder.setPositiveButton("Favorilere Ekle", DialogInterface.OnClickListener { _, _ ->
                    favs.add(f)
                    prefs.edit().putStringSet("favs", favs).apply()
                    Toast.makeText(this, f + " favorilere eklendi", Toast.LENGTH_SHORT).show()
                })
                builder.setNegativeButton("Kapat", null)
                builder.show()
            }
            content.addView(b)
        }
        text("Yeni firma ekle:")
        val et = EditText(this); et.hint = "Firma adı yaz"; content.addView(et)
        btn("Beyaz Listeye Ekle"){
            if(et.text.toString().trim().isNotEmpty()){ beyaz.add(et.text.toString().trim()); showBeyaz() }
        }
    }

    fun showKara(){
        clear(); title("Kara Liste")
        text("Bu numaralar engellenir ve Şüpheli Arama olarak gösterilir:")
        for(k in kara) card(k, "#FFEBEE")
        val et = EditText(this); et.hint = "Engellenecek numara yaz"; content.addView(et)
        btn("Kara Listeye Ekle"){
            if(et.text.toString().trim().isNotEmpty()){ kara.add(et.text.toString().trim() + " - Şüpheli Arama"); showKara() }
        }
    }

    fun showFav(){
        clear(); title("Favoriler - Acil Rehberim")
        text("Beyaz listeden eklediğin, acil durumda arayacağın kişiler:")
        if(favs.isEmpty()) text("Henüz favori yok. Beyaz Listeden Favorilere Ekle ye bas.")
        for(f in favs) card(f + " - Acil durumda ara", "#E8F5E9")
    }

    fun showBilinmeyen(){
        clear(); title("Bilinmeyen Numaralar")
        text("Sarı uyarı ile gösterilir:")
        for(n in bilinmeyen) card(n + " - Şüpheli Arama olabilir, dikkatli ol", "#FFFDE7")
        btn("Bu numarayı Kara Listeye Ekle"){
            if(bilinmeyen.isNotEmpty()){ kara.add(bilinmeyen[0] + " - Şüpheli Arama"); Toast.makeText(this, "Kara listeye eklendi", Toast.LENGTH_SHORT).show() }
        }
    }
}
