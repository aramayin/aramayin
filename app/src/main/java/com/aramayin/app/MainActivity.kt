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
    val kurumsalNumaralar = mapOf(
    "08508082101" to "A101", "08508229900" to "A101",
    "4445544" to "Acıbadem", "112" to "Acil Çağrı",
    "08508402538" to "AJet",
    "4442525" to "Akbank", "08502222525" to "Akbank",
    "4442727" to "Aksigorta", "4440128" to "Alarko Carrier",
    "4445666" to "Albaraka Türk", "08502225666" to "Albaraka Türk",
    "08502221030" to "Alfemo", "08503999999" to "Allianz",
    "125" to "Alo DASK", "02124636000" to "Alpet",
    "08503902153" to "Amazon Türkiye", "08507240850" to "Anadolu Sigorta",
    "153" to "Belediye", "03125071000" to "Ankara Büyükşehir Belediyesi",
    "02422495000" to "Antalya Büyükşehir Belediyesi",
    "03122421001" to "Arabica Coffee House", "4442552" to "Aras Kargo",
    "4440888" to "Arçelik", "4441804" to "Audi Türkiye",
    "186" to "Ayedaş", "4442298" to "Aytemiz",
    "03125840429" to "Başkent Doğalgaz", "08508005555" to "Bauhaus",
    "4440235" to "Baymak", "4442526" to "Beko",
    "08502223399" to "Bellona", "08502544444" to "BİM",
    "08502522569" to "BMW Türkiye", "4446333" to "Bosch",
    "4442967" to "Boyner", "4445474" to "Buderus",
    "4445464" to "Burger King", "4441600" to "Bursa Büyükşehir Belediyesi",
    "02123297500" to "Caffè Nero", "4441000" to "CarrefourSA",
    "08502507777" to "Casper", "150" to "CİMER",
    "08502260707" to "CK Enerji Akdeniz", "4446255" to "CK Enerji Boğaziçi",
    "02164120413" to "Daikin Türkiye", "08503332286" to "DeFacto",
    "08502221833" to "DemirDöküm", "08502220800" to "DenizBank",
    "4440040" to "DHL", "08508003487" to "Doğtaş",
    "4440322" to "E.C.A.", "08508000322" to "E.C.A.",
    "160" to "e-Devlet",
    "4442626" to "Emlak Katılım", "08502222626" to "Emlak Katılım",
    "4444372" to "Enerjisa", "08502223663" to "Enpara",
    "08508500987" to "Enza Home", "4448464" to "Espressolab",
    "4442255" to "Fiat Türkiye", "02162173535" to "File Market",
    "08502903356" to "FLO", "4443767" to "Ford Türkiye",
    "4440333" to "Garanti BBVA", "08502220333" to "Garanti BBVA",
    "08505325050" to "Getir", "08502106900" to "Gratis",
    "4447979" to "Grundig",
    "02163074440" to "Hakmar", "02163079393" to "Hakmar",
    "08502220400" to "Halkbank",
    "4444988" to "Hayat Finans", "08502242928" to "Hayat Finans",
    "08502228434" to "HDI Sigorta", "08502524000" to "Hepsiburada",
    "08507591400" to "HepsiJET", "4445498" to "Hyundai Türkiye",
    "187" to "İGDAŞ", "08502225546" to "İklimsa",
    "4444532" to "IKEA", "08502220600" to "ING",
    "08507240724" to "İş Bankası", "02121530000" to "İstanbul Büyükşehir Belediyesi",
    "4443344" to "İstikbal", "08502223344" to "İstikbal",
    "02322931200" to "İzmir Büyükşehir Belediyesi",
    "08508060626" to "Kablonet", "08503937070" to "Kahve Dünyası",
    "4443555" to "KFC",
    "08502095050" to "Koçtaş", "02164300300" to "Koçtaş",
    "4446162" to "Köfteci Yusuf", "08502087171" to "Koton",
    "4440123" to "Kuveyt Türk", "08502510123" to "Kuveyt Türk",
    "4444529" to "LC Waikiki", "4446543" to "LG Türkiye",
    "4444548" to "Liv Hospital", "08507550755" to "Mapfre Sigorta",
    "08502886284" to "Mavi", "4446262" to "McDonald's",
    "4444484" to "Medical Park", "08504606334" to "Medicana",
    "4447044" to "Medipol", "08502221500" to "MediaMarkt",
    "4447888" to "Memorial", "4446244" to "Mercedes-Benz Türkiye",
    "08502528800" to "Metro İstanbul",
    "4445040" to "Metro Türkiye", "02124787000" to "Metro Türkiye",
    "182" to "MHRS Randevu",
    "4441044" to "Migros", "08502004000" to "Migros",
    "08503104000" to "Migros Sanal Market", "4447500" to "Mitsubishi Electric",
    "08503330333" to "Millenicom", "4440606" to "MNG Kargo",
    "4443311" to "Mondihome", "08502223311" to "Mondihome",
    "08502551111" to "Monster Notebook", "08503330011" to "N11",
    "4440735" to "Opel Türkiye",
    "4446738" to "Opet", "08002619109" to "Opet",
    "08503400340" to "Papara", "08507249000" to "Pazarama",
    "08502506702" to "Pegasus",
    "08502226347" to "Petrol Ofisi", "08002110229" to "Petrol Ofisi",
    "4447720" to "Peugeot Türkiye", "08502227445" to "Philips",
    "4447677" to "Popeyes", "4441788" to "PTT Kargo",
    "08502220900" to "QNB", "4444729" to "Ray Sigorta",
    "4446622" to "Renault Türkiye", "08502597766" to "Rossmann",
    "184" to "Sağlık Bakanlığı SABİM", "4447711" to "Samsung Türkiye",
    "170" to "SGK / Çalışma Hayatı", "02123760000" to "Shell",
    "4446688" to "Siemens", "08508080000" to "ŞOK",
    "08502508181" to "Sompo Sigorta", "183" to "Sosyal Destek",
    "08508000729" to "Starbucks", "185" to "Su Arıza",
    "4440797" to "SunExpress", "08502220222" to "Superonline",
    "08502020202" to "Sürat Kargo",
    "4444855" to "Tarım Kredi KOOP Market", "03124100110" to "Tarım Kredi KOOP Market",
    "4448850" to "Tavuk Dünyası", "4448233" to "TCDD",
    "08502000666" to "TEB", "4448596" to "Tekzen",
    "08502225599" to "Teknosa", "08503330849" to "THY",
    "08502228644" to "Togg", "4448698" to "Toyota Türkiye",
    "08502585800" to "Trendyol", "175" to "Tüketici Danışma",
    "05325320000" to "Turkcell", "4440532" to "Turkcell",
    "4441444" to "Türk Telekom", "08502888080" to "TurkNet",
    "08502222244" to "Türkiye Finans", "08502022020" to "Türkiye Sigorta",
    "08502550066" to "UPS Türkiye", "08502222888" to "Vaillant Türkiye",
    "4444477" to "Vakıf Katılım", "08502021202" to "Vakıf Katılım",
    "08502220724" to "VakıfBank", "08502225656" to "Vatan Bilgisayar",
    "189" to "Vergi İletişim Merkezi", "08502224123" to "Vestel",
    "02165284600" to "Viessmann Türkiye", "08504802535" to "Vivense",
    "08505420542" to "Vodafone", "05425420000" to "Vodafone",
    "4448924" to "Volkswagen Türkiye", "08507559987" to "Watsons",
    "08502220444" to "Yapı Kredi", "08507555000" to "Yemeksepeti",
    "4449999" to "Yurtiçi Kargo",
    "4445952" to "Zara", "08002111002" to "Zara",
    "114" to "Zehir Danışma",
    "08502200000" to "Ziraat Bankası", "08502205000" to "Ziraat Katılım"
)
    var beyaz = ArrayList(kurumsalNumaralar.map { "${it.value}|${it.key}" })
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
