package id.ac.stiki.doleno.letssinau
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import id.ac.stiki.doleno.letssinau.dao.Level1Dao
import id.ac.stiki.doleno.letssinau.model.Level1Question

class LevelSatu : AppCompatActivity() {

    private lateinit var questionImage: ImageView
    private lateinit var answerButtons: List<ImageButton>
    private lateinit var level1Dao: Level1Dao
    private lateinit var questionList: MutableList<Level1Question>

    // declare audio
    private lateinit var clickSound: MediaPlayer
    private var effectSound: MediaPlayer? = null

    private var currentIndex = 0
    private var score = 0
    private val totalSoal = 15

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

        level1Dao = Level1Dao(this)

        questionList = level1Dao.getAllQuestions()

        answerButtons.forEachIndexed { index, button ->
            button.setOnClickListener {
                playClick()
                checkAnswer(index)
            }
        }

        if(questionList.isEmpty()){
            Toast.makeText(
                this,
                "Data soal tidak ditemukan",
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }else{
            loadQuestion()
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

    private fun getDrawableId(name: String): Int {
        return resources.getIdentifier(
            name,
            "drawable",
            packageName
        )
    }

    private fun loadQuestion() {

        val question = questionList[currentIndex]

        questionImage.setImageResource(
            getDrawableId(question.questionImage)
        )

        val options = listOf(
            question.option1,
            question.option2,
            question.option3
        )

        options.forEachIndexed { index, option ->

            val resId = getDrawableId(option)

            answerButtons[index].setImageResource(resId)

            answerButtons[index].tag = option

        }

    }

    private fun checkAnswer(selectedIndex: Int) {

        val question = questionList[currentIndex]

        val selectedAnswer = answerButtons[selectedIndex].tag.toString()

        val correctAnswer = question.correctAnswer

        if (selectedAnswer == correctAnswer) {
            score++
            playEffect(R.raw.benar)
            showResultPopup(
                true,
                getDrawableId(correctAnswer)
            )
        } else {
            playEffect(R.raw.salah)
            showResultPopup(
                false,
                getDrawableId(correctAnswer)
            )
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

            if(currentIndex < questionList.size) {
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
}

