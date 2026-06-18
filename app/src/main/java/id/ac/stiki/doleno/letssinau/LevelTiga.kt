package id.ac.stiki.doleno.letssinau
import android.app.Dialog
import android.content.Context
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LevelTiga : AppCompatActivity() {

    // declare view
    private lateinit var txtSoal: TextView
    private lateinit var layoutJawaban: LinearLayout
    private lateinit var btnSubmit: ImageButton

    // declare audio
    private lateinit var soundClick: MediaPlayer
    private lateinit var soundBenar: MediaPlayer
    private lateinit var soundSalah: MediaPlayer
    private lateinit var soundHasil: MediaPlayer

    // declare data
    private var indexSoal = 0
    private var benar = 0
    private var salah = 0
    private val jawabanUser = StringBuilder()

    // declare soal
    private val soalList = listOf(
        "JAYANYA", "RABASA", "RAMAYANA", "BANANA", "KAYANA",
        "DAKATA", "BATHARA", "NAMARA", "SAPAJAYA", "WAYALARA",
        "PASAJA", "JANABA", "BAYATHA", "KANA", "NYAWA"
    )

    // list jawaban
    private val jawabanList = listOf(
        listOf("ja", "ya", "nya"),
        listOf("ra", "ba", "sa"),
        listOf("ra", "ma", "ya", "na"),
        listOf("ba", "na", "na"),
        listOf("ka", "ya", "na"),
        listOf("da", "ka", "ta"),
        listOf("ba", "tha", "ra"),
        listOf("na", "ma", "ra"),
        listOf("sa", "pa", "ja", "ya"),
        listOf("wa", "ya", "la", "ra"),
        listOf("pa", "sa", "ja"),
        listOf("ja", "na", "ba"),
        listOf("ba", "ya", "tha"),
        listOf("ka", "na"),
        listOf("nya", "wa")
    )

    // map aksara
    private val aksaraMap = mapOf(
        "ha" to R.drawable.ha,
        "na" to R.drawable.na,
        "ca" to R.drawable.ca,
        "ra" to R.drawable.ra,
        "ka" to R.drawable.ka,
        "da" to R.drawable.da,
        "ta" to R.drawable.ta,
        "sa" to R.drawable.sa,
        "wa" to R.drawable.wa,
        "la" to R.drawable.la,
        "pa" to R.drawable.pa,
        "dha" to R.drawable.dha,
        "ja" to R.drawable.ja,
        "ya" to R.drawable.ya,
        "nya" to R.drawable.nya,
        "ma" to R.drawable.ma,
        "ga" to R.drawable.ga,
        "ba" to R.drawable.ba,
        "tha" to R.drawable.tha,
        "nga" to R.drawable.nga
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level_tiga)

        txtSoal = findViewById(R.id.txtSoal)
        layoutJawaban = findViewById(R.id.layoutJawaban)
        btnSubmit = findViewById(R.id.btnSubmit)

        soundClick = MediaPlayer.create(this, R.raw.allclick)
        soundBenar = MediaPlayer.create(this, R.raw.benar)
        soundSalah = MediaPlayer.create(this, R.raw.salah)
        soundHasil = MediaPlayer.create(this, R.raw.hasil)

        loadSoal()
        showLevel3InfoPopup()

        setKey(R.id.key_ha, "ha")
        setKey(R.id.key_na, "na")
        setKey(R.id.key_ca, "ca")
        setKey(R.id.key_ra, "ra")
        setKey(R.id.key_ka, "ka")
        setKey(R.id.key_da, "da")
        setKey(R.id.key_ta, "ta")
        setKey(R.id.key_sa, "sa")
        setKey(R.id.key_wa, "wa")
        setKey(R.id.key_la, "la")
        setKey(R.id.key_pa, "pa")
        setKey(R.id.key_dha, "dha")
        setKey(R.id.key_ja, "ja")
        setKey(R.id.key_ya, "ya")
        setKey(R.id.key_nya, "nya")
        setKey(R.id.key_ma, "ma")
        setKey(R.id.key_ga, "ga")
        setKey(R.id.key_ba, "ba")
        setKey(R.id.key_tha, "tha")
        setKey(R.id.key_nga, "nga")

        btnSubmit.setOnClickListener {
            playClick()
            cekJawaban()
        }
    }

    private fun showLevel3InfoPopup() {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_info_level3)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.setCancelable(false)

        dialog.findViewById<ImageButton>(R.id.btnMulaiLevel3)
            .setOnClickListener {
                playClick() // 🔊 sound klik
                dialog.dismiss()
            }

        dialog.show()
    }


    private fun loadSoal() {
        txtSoal.text = soalList[indexSoal]
        jawabanUser.clear()
        layoutJawaban.removeAllViews()
    }

    private fun setKey(id: Int, value: String) {
        findViewById<ImageButton>(id).setOnClickListener {
            playClick()
            jawabanUser.append("$value ")

            val img = ImageView(this)
            img.setImageResource(aksaraMap[value]!!)
            img.layoutParams = LinearLayout.LayoutParams(90, 90).apply {
                setMargins(6, 6, 6, 6)
            }
            layoutJawaban.addView(img)
        }
    }

    private fun cekJawaban() {
        val user = jawabanUser.toString().trim()
        val kunci = jawabanList[indexSoal].joinToString(" ")

        if (user == kunci) {
            benar++
            soundBenar.start()
            showPopup(true, jawabanList[indexSoal])
        } else {
            salah++
            soundSalah.start()
            showPopup(false, jawabanList[indexSoal])
        }
    }

    private fun showPopup(isBenar: Boolean, jawabanBenar: List<String>) {
        val dialog = Dialog(this)
        dialog.setContentView(
            if (isBenar) R.layout.popup_benar else R.layout.dialog_salahhh
        )
        dialog.setCancelable(false)

        if (!isBenar) {
            val layoutBenar = dialog.findViewById<LinearLayout>(R.id.layoutJawabanBenar)
            layoutBenar.removeAllViews()

            for (aksara in jawabanBenar) {
                val img = ImageView(this)
                img.setImageResource(aksaraMap[aksara]!!)
                img.layoutParams = LinearLayout.LayoutParams(100, 100).apply {
                    setMargins(8, 8, 8, 8)
                }
                layoutBenar.addView(img)
            }
        }

        dialog.findViewById<ImageButton>(R.id.btnOk).setOnClickListener {
            dialog.dismiss()
            nextSoal()
        }

        dialog.show()
    }

    private fun nextSoal() {
        indexSoal++
        if (indexSoal < soalList.size) {
            loadSoal()
        } else {
            soundHasil.start()
            showResultDialog()
        }
    }

    private fun showResultDialog() {

        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_hasil_level3)
        dialog.setCancelable(false)

        // prefs untuk USER NAME
        val prefs = getSharedPreferences("LetsSinauPrefs", MODE_PRIVATE)
        val namaUser = prefs.getString("userName", "Pemain")

        // prefs khusus MEDAL (dibaca oleh GaleryActivity)
        val medalPrefs = getSharedPreferences("USER_DATA", MODE_PRIVATE)
        val editor = medalPrefs.edit()

        val nilai = benar * 10

        dialog.findViewById<TextView>(R.id.txtNama).text = "Selamat $namaUser! ✨"
        dialog.findViewById<TextView>(R.id.txtBenar).text = "Benar : $benar"
        dialog.findViewById<TextView>(R.id.txtSalah).text = "Salah : $salah"
        dialog.findViewById<TextView>(R.id.txtNilai).text = "Nilai : $nilai"

        val imgMedal = dialog.findViewById<ImageView>(R.id.imgMedal)

        when {
            nilai == 150 -> {
                imgMedal.setImageResource(R.drawable.gold3)
                editor.putBoolean("bronze_lv3", true)
                editor.putBoolean("silver_lv3", true)
                editor.putBoolean("gold_lv3", true)
            }

            nilai >= 100 -> {
                imgMedal.setImageResource(R.drawable.silver3)
                editor.putBoolean("bronze_lv3", true)
                editor.putBoolean("silver_lv3", true)
            }

            nilai >= 40 -> {
                imgMedal.setImageResource(R.drawable.bronze3)
                editor.putBoolean("bronze_lv3", true)
            }

            else -> {
                imgMedal.setImageResource(R.drawable.bronze3)
                editor.putBoolean("bronze_lv3", true)
            }
        }

        editor.apply()

        dialog.findViewById<ImageButton>(R.id.btnSelesai)
            .setOnClickListener {
                dialog.dismiss()
                finish()
            }

        dialog.show()
    }


    private fun playClick() {
        if (::soundClick.isInitialized) {
            if (soundClick.isPlaying) soundClick.seekTo(0)
            soundClick.start()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (::soundClick.isInitialized) soundClick.release()
        if (::soundBenar.isInitialized) soundBenar.release()
        if (::soundSalah.isInitialized) soundSalah.release()
        if (::soundHasil.isInitialized) soundHasil.release()
    }
}
