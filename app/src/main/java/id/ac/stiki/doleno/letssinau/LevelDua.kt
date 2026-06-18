package id.ac.stiki.doleno.letssinau
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LevelDua : AppCompatActivity() {

    private lateinit var imageQuestion: ImageView
    private lateinit var edtJawaban: EditText
    private lateinit var btnSubmit: ImageButton

    // deklarasi audio
    private lateinit var clickSound: MediaPlayer
    private var effectSound: MediaPlayer? = null

    private var currentIndex = 0
    private var score = 0
    private val totalSoal = 15

    private val questions = listOf(
        Question(R.drawable.soall1, "hanaca"),
        Question(R.drawable.soall2, "canaha"),
        Question(R.drawable.soall3, "nahaca"),
        Question(R.drawable.soall4, "lawasa"),
        Question(R.drawable.soall5, "sawala"),
        Question(R.drawable.soall6, "dadawa"),
        Question(R.drawable.soall7, "jayanya"),
        Question(R.drawable.soall8, "mathatha"),
        Question(R.drawable.soall9, "thangatha"),
        Question(R.drawable.soall10, "ngabatha"),
        Question(R.drawable.soall11, "nyamatha"),
        Question(R.drawable.soall12, "dajaya"),
        Question(R.drawable.soall13, "caraka"),
        Question(R.drawable.soall14, "kanaka"),
        Question(R.drawable.soall15, "matata")
    ).shuffled()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level_dua)

        imageQuestion = findViewById(R.id.imageViewQuestion)
        edtJawaban = findViewById(R.id.editTextAnswer)
        btnSubmit = findViewById(R.id.buttonSubmit)

        // init clik
        clickSound = MediaPlayer.create(this, R.raw.allclick)

        loadQuestion()
        showLevel2InfoPopup()

        btnSubmit.setOnClickListener {
            playClick()
            checkAnswer()
        }
    }

    private fun showLevel2InfoPopup() {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_info_level2)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.setCancelable(false)

        dialog.findViewById<ImageButton>(R.id.btnMulaiLevel2).setOnClickListener {
            playClick()
            dialog.dismiss()
        }

        dialog.show()
    }


    // bunyi klik
    private fun playClick() {
        if (clickSound.isPlaying) clickSound.seekTo(0)
        clickSound.start()
    }

    // efek audio
    private fun playEffect(resId: Int) {
        effectSound?.release()
        effectSound = MediaPlayer.create(this, resId)
        effectSound?.start()
    }

    // memuat soal
    private fun loadQuestion() {
        imageQuestion.setImageResource(questions[currentIndex].imageRes)
        edtJawaban.setText("")
    }

    // cek jawaban
    private fun checkAnswer() {
        val userAnswer = edtJawaban.text.toString().trim().lowercase()
        val correctAnswer = questions[currentIndex].answer

        if (userAnswer == correctAnswer) {
            score++
            playEffect(R.raw.benar)
            showResultPopup(true, correctAnswer)
        } else {
            playEffect(R.raw.salah)
            showResultPopup(false, correctAnswer)
        }
    }

    // popup untuk jawaban salah dan benar
    private fun showResultPopup(isCorrect: Boolean, correctAnswer: String) {
        val dialog = Dialog(this)
        dialog.setContentView(
            if (isCorrect) R.layout.dialog_benar else R.layout.dialog_salahh
        )
        dialog.setCancelable(false)

        if (!isCorrect) {
            dialog.findViewById<TextView>(R.id.txtJawabanBenar)
                ?.text = "Jawaban benar: $correctAnswer"
        }

        dialog.findViewById<ImageButton>(R.id.btnOk).setOnClickListener {
            playClick()
            dialog.dismiss()
            currentIndex++

            if (currentIndex < totalSoal) {
                loadQuestion()
            } else {
                finishQuiz()
            }
        }

        dialog.show()
    }

    // quiz selesai
    private fun finishQuiz() {
        playEffect(R.raw.hasil)

        val salah = totalSoal - score
        val nilai = score * 10

        val medalRes = when {
            score == 15 -> R.drawable.gold2
            score >= 10 -> R.drawable.silver2
            else -> R.drawable.bronze2
        }

        saveMedal(score)

        val prefs = getSharedPreferences("LetsSinauPrefs", MODE_PRIVATE)
        val namaUser = prefs.getString("userName", "Siswa")

        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_hasil_level)
        dialog.setCancelable(false)

        dialog.findViewById<TextView>(R.id.txtNama).text = "Selamat $namaUser! ✨"
        dialog.findViewById<TextView>(R.id.txtBenar).text = "Benar : $score"
        dialog.findViewById<TextView>(R.id.txtSalah).text = "Salah : $salah"
        dialog.findViewById<TextView>(R.id.txtNilai).text = "Nilai : $nilai"
        dialog.findViewById<ImageView>(R.id.imgMedal).setImageResource(medalRes)

//        dialog.findViewById<ImageButton>(R.id.btnGaleri).setOnClickListener {
//            playClick()
//            dialog.dismiss()
//            startActivity(Intent(this, GaleryActivity::class.java))
//            finish()
//        }

        dialog.findViewById<ImageButton>(R.id.btnSelesai).setOnClickListener {
            playClick()
            dialog.dismiss()
            finish()
        }

        dialog.show()
    }

    // untuk save medal
    private fun saveMedal(score: Int) {
        val pref = getSharedPreferences("USER_DATA", Context.MODE_PRIVATE)
        val edit = pref.edit()

        when {
            score == 15 -> {
                edit.putBoolean("bronze_lv2", true)
                edit.putBoolean("silver_lv2", true)
                edit.putBoolean("gold_lv2", true)
            }
            score >= 10 -> {
                edit.putBoolean("bronze_lv2", true)
                edit.putBoolean("silver_lv2", true)
            }
            else -> {
                edit.putBoolean("bronze_lv2", true)
            }
        }
        edit.apply()
    }

    override fun onDestroy() {
        super.onDestroy()
        clickSound.release()
        effectSound?.release()
        effectSound = null
    }

    data class Question(
        val imageRes: Int,
        val answer: String
    )
}
