package id.ac.stiki.doleno.letssinau
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LevelSatu : AppCompatActivity() {

    private lateinit var questionImage: ImageView
    private lateinit var answerButtons: List<ImageButton>

    // declare audio
    private lateinit var clickSound: MediaPlayer
    private var effectSound: MediaPlayer? = null

    private var currentIndex = 0
    private var score = 0
    private val totalSoal = 15

    private lateinit var shuffledQuestions: MutableList<Question>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level_satu)

        questionImage = findViewById(R.id.questionImage)
        answerButtons = listOf(
            findViewById(R.id.answerImageButton1),
            findViewById(R.id.answerImageButton2),
            findViewById(R.id.answerImageButton3)
        )

        // init click sound
        clickSound = MediaPlayer.create(this, R.raw.allclick)

        shuffledQuestions = getQuestions().shuffled().toMutableList()

        answerButtons.forEachIndexed { index, button ->
            button.setOnClickListener {
                playClick()
                checkAnswer(index)
            }
        }

        loadQuestion()
        showLevelInfoPopup()
    }

    private fun showLevelInfoPopup() {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_info_level1)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.setCancelable(false)

        dialog.findViewById<ImageButton>(R.id.btnMulaiLevel1).setOnClickListener {
            playClick()
            dialog.dismiss()
        }

        dialog.show()
    }


    // handle click sound
    private fun playClick() {
        if (clickSound.isPlaying) clickSound.seekTo(0)
        clickSound.start()
    }

    // efek sound
    private fun playEffect(resId: Int) {
        effectSound?.release()
        effectSound = MediaPlayer.create(this, resId)
        effectSound?.start()
    }

    // handle soal level 1
    private fun getQuestions(): List<Question> {
        return listOf(
            Question(R.drawable.soalsatu, listOf(R.drawable.jha, R.drawable.jla, R.drawable.jta), 0),
            Question(R.drawable.soaldua, listOf(R.drawable.jna, R.drawable.jda, R.drawable.jka), 2),
            Question(R.drawable.soaltiga, listOf(R.drawable.jpa, R.drawable.jda, R.drawable.jma), 1),
            Question(R.drawable.soalempat, listOf(R.drawable.jwa, R.drawable.jha, R.drawable.jnga), 0),
            Question(R.drawable.soallima, listOf(R.drawable.jla, R.drawable.jpa, R.drawable.jga), 1),
            Question(R.drawable.soalenam, listOf(R.drawable.jma, R.drawable.jta, R.drawable.jga), 0),
            Question(R.drawable.soaltujuh, listOf(R.drawable.jdha, R.drawable.jna, R.drawable.jha), 2),
            Question(R.drawable.soaldelapan, listOf(R.drawable.jsa, R.drawable.jla, R.drawable.jma), 1),
            Question(R.drawable.soalsembilan, listOf(R.drawable.jca, R.drawable.jja, R.drawable.jya), 0),
            Question(R.drawable.soalsepuluh, listOf(R.drawable.jtha, R.drawable.jta, R.drawable.jma), 1),
            Question(R.drawable.soalsebelas, listOf(R.drawable.jsa, R.drawable.jka, R.drawable.jpa), 0),
            Question(R.drawable.soalduabelas, listOf(R.drawable.jya, R.drawable.jga, R.drawable.jja), 2),
            Question(R.drawable.soaltigabelas, listOf(R.drawable.jsa, R.drawable.jya, R.drawable.jda), 1),
            Question(R.drawable.soalempatbelas, listOf(R.drawable.jnya, R.drawable.jra, R.drawable.jba), 0),
            Question(R.drawable.soallimabelas, listOf(R.drawable.jla, R.drawable.jba, R.drawable.jta), 1),
        )
    }

    private fun loadQuestion() {
        val question = shuffledQuestions[currentIndex]
        questionImage.setImageResource(question.questionImage)

        question.answers.shuffled().forEachIndexed { index, res ->
            answerButtons[index].setImageResource(res)
            answerButtons[index].tag = res
        }
    }

    private fun checkAnswer(selectedIndex: Int) {
        val question = shuffledQuestions[currentIndex]
        val selectedAnswer = answerButtons[selectedIndex].tag as Int
        val correctAnswer = question.answers[question.correctAnswerIndex]

        if (selectedAnswer == correctAnswer) {
            score++
            playEffect(R.raw.benar)
            showResultPopup(true, correctAnswer)
        } else {
            playEffect(R.raw.salah)
            showResultPopup(false, correctAnswer)
        }
    }

    // popup untuk jawaban benar dan salah
    private fun showResultPopup(isCorrect: Boolean, correctAnswer: Int) {
        val dialog = Dialog(this)
        dialog.setContentView(
            if (isCorrect) R.layout.dialog_benar else R.layout.dialog_salah
        )
        dialog.setCancelable(false)

        if (!isCorrect) {
            dialog.findViewById<ImageView>(R.id.imgJawabanBenar)
                ?.setImageResource(correctAnswer)
        }

        dialog.findViewById<ImageButton>(R.id.btnOk).setOnClickListener {
            playClick()
            dialog.dismiss()
            currentIndex++

            if (currentIndex < shuffledQuestions.size) {
                loadQuestion()
            } else {
                finishQuiz()
            }
        }

        dialog.show()
    }

    // finish
    private fun finishQuiz() {
        playEffect(R.raw.hasil)

        val salah = totalSoal - score
        val nilai = score * 10

        val medalKey = when {
            score == 15 -> "GOLD"
            score >= 10 -> "SILVER"
            else -> "BRONZE"
        }

        saveMedalLevel1(medalKey)

        val prefsNama = getSharedPreferences("LetsSinauPrefs", MODE_PRIVATE)
        val namaUser = prefsNama.getString("userName", "Siswa")

        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_hasil_level)
        dialog.setCancelable(false)

        dialog.findViewById<TextView>(R.id.txtNama).text = "Selamat $namaUser! ✨"
        dialog.findViewById<TextView>(R.id.txtBenar).text = "Benar : $score"
        dialog.findViewById<TextView>(R.id.txtSalah).text = "Salah : $salah"
        dialog.findViewById<TextView>(R.id.txtNilai).text = "Nilai : $nilai"

        val imgMedal = dialog.findViewById<ImageView>(R.id.imgMedal)
        imgMedal.setImageResource(
            when (medalKey) {
                "GOLD" -> R.drawable.gold1
                "SILVER" -> R.drawable.silver1
                else -> R.drawable.bronze1
            }
        )

        dialog.findViewById<ImageButton>(R.id.btnSelesai).setOnClickListener {
            playClick()
            dialog.dismiss()
            finish()
        }

        dialog.show()
    }

    // untuk simpan medal
    private fun saveMedalLevel1(medal: String) {
        val pref = getSharedPreferences("USER_DATA", Context.MODE_PRIVATE)
        val editor = pref.edit()

        when (medal) {
            "GOLD" -> {
                editor.putBoolean("bronze_lv1", true)
                editor.putBoolean("silver_lv1", true)
                editor.putBoolean("gold_lv1", true)
            }
            "SILVER" -> {
                editor.putBoolean("bronze_lv1", true)
                editor.putBoolean("silver_lv1", true)
            }
            "BRONZE" -> {
                editor.putBoolean("bronze_lv1", true)
            }
        }
        editor.apply()
    }

    override fun onDestroy() {
        super.onDestroy()
        clickSound.release()
        effectSound?.release()
        effectSound = null
    }

    data class Question(
        val questionImage: Int,
        val answers: List<Int>,
        val correctAnswerIndex: Int
    )
}

