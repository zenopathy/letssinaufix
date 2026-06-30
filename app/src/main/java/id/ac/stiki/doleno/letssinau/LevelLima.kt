package id.ac.stiki.doleno.letssinau
import android.Manifest
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.media.MediaPlayer
import android.os.Bundle
import android.speech.*
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import java.util.*
import id.ac.stiki.doleno.letssinau.dao.Level5Dao
import id.ac.stiki.doleno.letssinau.model.Level5Question

class LevelLima : AppCompatActivity() {

    private lateinit var imageSoal: ImageView
    private lateinit var btnRekam: ImageButton
    private lateinit var tvHasil: TextView

    private lateinit var level5Dao: Level5Dao

    private lateinit var questionList: MutableList<Level5Question>

    private var indexSoal = 0
    private var jumlahBenar = 0
    private var jumlahSalah = 0
    private val totalSoal = 15



    private lateinit var speechRecognizer: SpeechRecognizer

    private lateinit var soundRekam: MediaPlayer
    private lateinit var soundBenar: MediaPlayer
    private lateinit var soundSalah: MediaPlayer
    private lateinit var soundFinish: MediaPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level_lima)

        imageSoal = findViewById(R.id.imageSoal)
        btnRekam = findViewById(R.id.btnRekam)
        tvHasil = findViewById(R.id.tvHasil)

        soundRekam = MediaPlayer.create(this, R.raw.allclick)
        soundBenar = MediaPlayer.create(this, R.raw.benar)
        soundSalah = MediaPlayer.create(this, R.raw.salah)
        soundFinish = MediaPlayer.create(this, R.raw.hasil)

        level5Dao = Level5Dao(this)

        questionList = level5Dao.getAllQuestions()

        cekPermission()
        setupSpeech()
        tampilkanSoal()
        showLevel5InfoPopup()

        btnRekam.setOnClickListener {
            soundRekam.start()
            tvHasil.text = "Mendengarkan..."
            startListening()
        }
    }

    private fun showLevel5InfoPopup() {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_info_level5)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.setCancelable(false)

        dialog.findViewById<ImageButton>(R.id.btnMulaiLevel5)
            .setOnClickListener {
                soundRekam.start()
                dialog.dismiss()
            }

        dialog.show()
    }

    private fun getDrawableId(name: String): Int {
        return resources.getIdentifier(
            name,
            "drawable",
            packageName
        )
    }

    private fun tampilkanSoal() {

        val question = questionList[indexSoal]

        imageSoal.setImageResource(
            getDrawableId(question.questionImage)
        )

    }

    private fun cekJawaban(jawabanUser: String) {
        val jawabanBenar = questionList[indexSoal].answer

        val similarityScore = similarity(jawabanUser, jawabanBenar)
        val persen = (similarityScore * 100).toInt()

        if (similarityScore >= 0.8f) {
            jumlahBenar++
            tampilDialogBenar(persen)
        } else {
            jumlahSalah++
            tampilDialogSalah(jawabanBenar, persen)
        }
    }

    private fun tampilDialogBenar(persen: Int) {

        soundBenar.start()

        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_benar_level5)
        dialog.setCancelable(false)

        val txtPersen = dialog.findViewById<TextView>(R.id.txtPersen)
        val btnOk = dialog.findViewById<Button>(R.id.btnOkBenar)

        txtPersen.text = "Kemiripan: $persen%"

        btnOk.setOnClickListener {
            dialog.dismiss()
            lanjutSoal()
        }

        dialog.show()
    }

    private fun tampilDialogSalah(jawabanBenar: String, persen: Int) {

        soundSalah.start()

        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_salah_level5)
        dialog.setCancelable(false)

        val txtJawaban = dialog.findViewById<TextView>(R.id.txtJawabanBenar)
        val txtPersen = dialog.findViewById<TextView>(R.id.txtPersenSalah)
        val btnOk = dialog.findViewById<Button>(R.id.btnOk)

        txtJawaban.text = "Jawaban benar: $jawabanBenar"
        txtPersen.text = "Kemiripan: $persen%"

        btnOk.setOnClickListener {
            dialog.dismiss()
            lanjutSoal()
        }

        dialog.show()
    }



    private fun lanjutSoal() {
        if (indexSoal < questionList.lastIndex) {
            indexSoal++
            tampilkanSoal()
        } else {
            tampilDialogHasil()
        }
    }

    private fun tampilDialogHasil() {

        soundFinish.start()

        val prefs = getSharedPreferences("LetsSinauPrefs", MODE_PRIVATE)

        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_hasil_level5)
        dialog.setCancelable(false)

        val nama = prefs.getString("userName", "Pemain")
        val nilai = (jumlahBenar * 100) / totalSoal

        dialog.findViewById<TextView>(R.id.txtUcapan).text =
            "Selamat $nama! ✨"

        dialog.findViewById<TextView>(R.id.txtNilai).text =
            "Nilai : $nilai"

        dialog.findViewById<TextView>(R.id.txtDetail).text =
            "Benar: $jumlahBenar\nSalah: $jumlahSalah"

        val imgMedal = dialog.findViewById<ImageView>(R.id.imgMedal)

        // DEFAULT HIDE
        imgMedal.setImageDrawable(null)

        val pref = getSharedPreferences("USER_DATA", Context.MODE_PRIVATE)
        val editor = pref.edit()

        when {
            nilai >= 100 -> {
                imgMedal.setImageResource(R.drawable.gold5)
                editor.putBoolean("bronze_lv5", true)
                editor.putBoolean("silver_lv5", true)
                editor.putBoolean("gold_lv5", true)
            }

            nilai >= 70 -> {
                imgMedal.setImageResource(R.drawable.silver5)
                editor.putBoolean("bronze_lv5", true)
                editor.putBoolean("silver_lv5", true)
            }

            nilai >= 40 -> {
                imgMedal.setImageResource(R.drawable.bronze5)
                editor.putBoolean("bronze_lv5", true)
            }

            else -> {
                // kalau nilai < 40
                imgMedal.setImageResource(R.drawable.bronze5) // atau kosongkan
                editor.putBoolean("bronze_lv5", true)
            }
        }

        editor.commit() // pakai commit biar langsung tersimpan

        dialog.findViewById<Button>(R.id.btnOk).setOnClickListener {
            dialog.dismiss()
            finish()
        }

        dialog.show()
    }


    private fun levenshtein(a: String, b: String): Int {
        val dp = Array(a.length + 1) { IntArray(b.length + 1) }

        for (i in 0..a.length) dp[i][0] = i
        for (j in 0..b.length) dp[0][j] = j

        for (i in 1..a.length) {
            for (j in 1..b.length) {
                val cost = if (a[i - 1] == b[j - 1]) 0 else 1
                dp[i][j] = minOf(
                    dp[i - 1][j] + 1,
                    dp[i][j - 1] + 1,
                    dp[i - 1][j - 1] + cost
                )
            }
        }

        return dp[a.length][b.length]
    }

    private fun similarity(a: String, b: String): Float {
        val dist = levenshtein(
            a.lowercase(Locale.getDefault()),
            b.lowercase(Locale.getDefault())
        )
        return 1f - dist.toFloat() / maxOf(a.length, b.length)
    }

    private fun setupSpeech() {
        speechRecognizer = SpeechRecognizer.createSpeechRecognizer(this)
        speechRecognizer.setRecognitionListener(object : RecognitionListener {

            override fun onResults(results: Bundle) {
                val teks = results.getStringArrayList(
                    SpeechRecognizer.RESULTS_RECOGNITION
                )?.firstOrNull() ?: ""

                tvHasil.text = "Kamu berkata: $teks"
                cekJawaban(teks)
            }

            override fun onError(error: Int) {
                Toast.makeText(
                    this@LevelLima,
                    "Gagal merekam suara",
                    Toast.LENGTH_SHORT
                ).show()
            }

            override fun onReadyForSpeech(params: Bundle?) {}
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {}
            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })
    }

    private fun startListening() {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
        intent.putExtra(
            RecognizerIntent.EXTRA_LANGUAGE_MODEL,
            RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
        )
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "id-ID")
        speechRecognizer.startListening(intent)
    }

    private fun cekPermission() {
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.RECORD_AUDIO
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.RECORD_AUDIO),
                100
            )
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        speechRecognizer.destroy()
        soundRekam.release()
        soundBenar.release()
        soundSalah.release()
        soundFinish.release()
    }
}
