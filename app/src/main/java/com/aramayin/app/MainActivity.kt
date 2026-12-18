package com.aramayin.app

import android.os.Bundle
import android.widget.*
import android.view.*
import android.graphics.*
import android.content.*
import androidx.appcompat.app.AppCompatActivity
import android.app.AlertDialog
import android.content.DialogInterface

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

        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setBackgroundColor(Color.WHITE) }
        content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(32,32,32,32) }
        root.addView(content, LinearLayout.LayoutParams(-1,0,1f))

        val nav = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; setBackgroundColor(Color.parseColor("#F1F1F1")) }
        val tabs = listOf("Anasayfa","Beyaz Liste","Kara Liste","Favoriler","Bilinmeyen")
        for(t in tabs){
            val btn = Button(this).apply { text = t; textSize = 11f; setBackgroundColor(Color.TRANSPARENT) }
            btn.setOnClickListener {
                when(t){
                    "Anasayfa" -> showHome()
                    "Beyaz Liste" -> showBeyaz()
                    "Kara Liste" -> showKara()
                    "Favoriler" -> showFav()
                    "Bilinmeyen" -> showBilinmeyen()
                }
            }
            nav.addView(btn, LinearLayout.LayoutParams(0,-2,1f))
        }
        root.addView(nav)
        setContentView(root)
        showHome()
    }

    fun clear(){ content.removeAllViews() }
    fun title(s:String){ val t=TextView(this); t.text=s; t.textSize=24f; t.setTypeface(null,Typeface.BOLD); content.addView(t) }
    fun text(s:String){ val t=TextView(this); t.text=s; t.textSize=16f; t.setPadding(0,12,0,12); content.addView(t) }
    fun btn(s:String, l:()->Unit){ val b=Button(this); b.text=s; b.setOnClickListener{ l() }; content.addView(b) }
    fun card(s:String, bg:String){ val t=TextView(this); t.text=s; t.textSize=16f; t.setPadding(28,28,28,28); t.setBackgroundColor(Color.parseColor(bg)); val p=LinearLayout.LayoutParams(-1,-2); p.setMargins(0,12,0,12); content.addView(t,p) }

    fun showHome(){
        clear(); title("Aramayın!")
        text("Gelen aramalar renklere göre gösterilir:")
        card("🔴  KIRMIZI - Kara Liste / Şüpheli Arama\nEngellenir", "#FFEBEE")
        card("🟡  SARI - Bilinmeyen Numara\nDikkatli ol, sarı uyarı ile gösterilir", "#FFFDE7")
        card("🟢  YEŞİL - Beyaz Liste / Güvenli\nServis, kargo, favoriler", "#E8F5E9")
        text("\n⭐ PRO SÜRÜM")
        text("Pro ile: Sınırsız engelleme, gelişmiş spam veritabanı, acil durum rehberi yedeği ve reklamsız kullanım.")
        btn("⭐ Favorilerimi Gör"){ showFav() }
        btn("📋 Beyaz Listeyi Gör"){ showBeyaz() }
    }

    fun showBeyaz(){
        clear(); title("Beyaz Liste")
        text("Güvenli firmalar. Tıklayınca açılır:")
        for(f in beyaz){
            val b=Button(this); b.text="▶  $f  (tıkla, aç)"
            b.setOnClickListener{
                AlertDialog.Builder(this).setTitle(f)
                .setMessage("$f güvenli listededir.\nFavorilere ekleyip acil durumda arayacağın kişiler rehberine eklemek ister misin?")
                .setPositiveButton("⭐ Favorilere Ekle", DialogInterface.OnClickListener { _, _ ->
    favs.add(f)
    prefs.edit().putStringSet("favs", favs).apply()
    Toast.makeText(this, "$f favorilere eklendi", Toast.LENGTH_SHORT).show()
})
                }
                .setNegativeButton("Kapat", null).show()
            }
            content.addView(b)
        }
        text("\n+ Yeni firma ekle:")
        val et=EditText(this); et.hint="Firma adı yaz, örn: Daikin"; content.addView(et)
        btn("➕ Beyaz Listeye Ekle"){
            if(et.text.toString().trim().isNotEmpty()){ beyaz.add(et.text.toString().trim()); showBeyaz() }
        }
    }

    fun showKara(){
        clear(); title("Kara Liste")
        text("Bu numaralar engellenir ve Şüpheli Arama olarak gösterilir:")
        for(k in kara) card("🔴  $k", "#FFEBEE")
        val et=EditText(this); et.hint="Engellenecek numara yaz"; content.addView(et)
        btn("⛔ Kara Listeye Ekle"){
            if(et.text.toString().trim().isNotEmpty()){ kara.add(et.text.toString().trim()+" - Şüpheli Arama"); showKara() }
        }
    }

    fun showFav(){
        clear(); title("⭐ Favoriler - Acil Rehberim")
        text("Beyaz listeden eklediğin, acil durumda arayacağın kişiler / firmalar:")
        if(favs.isEmpty()) text("Henüz favori yok.\nBeyaz Liste'den ⭐ Favorilere Ekle'ye bas.")
        for(f in favs) card("⭐  $f  - Acil durumda ara", "#E8F5E9")
    }

    fun showBilinmeyen(){
        clear(); title("Bilinmeyen Numaralar")
        text("Sarı uyarı ile gösterilir. Tanımadığın numaralar:")
        for(n in bilinmeyen) card("🟡  $n\nŞüpheli Arama olabilir, dikkatli ol", "#FFFDE7")
        btn("Bu numarayı Kara Listeye Ekle"){
            if(bilinmeyen.isNotEmpty()){ kara.add(bilinmeyen[0]+" - Şüpheli Arama"); Toast.makeText(this,"Kara listeye eklendi",Toast.LENGTH_SHORT).show() }
        }
    }
}
