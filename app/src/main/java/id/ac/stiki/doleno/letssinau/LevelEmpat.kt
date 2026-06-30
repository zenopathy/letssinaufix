package id.ac.stiki.doleno.letssinau
import android.app.Dialog
import android.content.Context
import android.media.MediaPlayer
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import id.ac.stiki.doleno.letssinau.dao.Level4Dao
import id.ac.stiki.doleno.letssinau.model.Level4Question

class LevelEmpat : AppCompatActivity() {

    private lateinit var rvCard: RecyclerView
    private lateinit var txtTimer: TextView
    private lateinit var adapter: MemoryCardAdapter

    private lateinit var soundClick: MediaPlayer
    private lateinit var soundBenar: MediaPlayer
    private lateinit var soundHasil: MediaPlayer

    private lateinit var level4Dao: Level4Dao
    private lateinit var questionList: MutableList<Level4Question>

    private var firstIndex: Int? = null
    private var isBusy = false
    private var score = 0
    private var matched = 0
    private var isGameFinished = false

    private lateinit var timer: CountDownTimer

    private val cards = mutableListOf<MemoryCard>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level_empat)

        rvCard = findViewById(R.id.rvCard)
        txtTimer = findViewById(R.id.txtTimer)

        soundClick = MediaPlayer.create(this, R.raw.allclick)
        soundBenar = MediaPlayer.create(this, R.raw.benar)
        soundHasil = MediaPlayer.create(this, R.raw.hasil)

        level4Dao = Level4Dao(this)

        questionList = level4Dao.getAllCards()

        questionList.forEach {

            val resId = getDrawableId(it.imageName)

            cards.add(MemoryCard(resId))
            cards.add(MemoryCard(resId))

        }

        cards.shuffle()

        adapter = MemoryCardAdapter(this, cards) { index ->
            handleCardClick(index)
        }

        rvCard.layoutManager = GridLayoutManager(this, 4)
        rvCard.adapter = adapter

        showLevel4InfoPopup()
    }

    private fun showLevel4InfoPopup() {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_info_level4)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.setCancelable(false)

        dialog.findViewById<ImageButton>(R.id.btnMulaiLevel4)
            .setOnClickListener {
                dialog.dismiss()
                startTimer() // Timer mulai setelah klik OK
            }

        dialog.show()
    }


    private fun handleCardClick(index: Int) {
        if (isBusy || isGameFinished) return

        val card = cards[index]
        if (card.isOpen || card.isMatched) return

        soundClick.start()
        card.isOpen = true
        adapter.notifyItemChanged(index)

        if (firstIndex == null) {
            firstIndex = index
        } else {
            val first = firstIndex!!
            isBusy = true

            if (cards[first].imageRes == card.imageRes) {
                cards[first].isMatched = true
                card.isMatched = true
                score += 10
                matched++
                soundBenar.start()

                resetTurn()
                if (matched == 10) finishGame()
            } else {
                rvCard.postDelayed({
                    cards[first].isOpen = false
                    card.isOpen = false
                    adapter.notifyItemChanged(first)
                    adapter.notifyItemChanged(index)
                    resetTurn()
                }, 700)
            }
        }
    }

    private fun resetTurn() {
        firstIndex = null
        isBusy = false
    }

    private fun startTimer() {
        timer = object : CountDownTimer(60000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                txtTimer.text = "Waktu: ${millisUntilFinished / 1000}"
            }

            override fun onFinish() {
                finishGame()
            }
        }.start()
    }

    private fun finishGame() {
        if (isGameFinished || isFinishing) return
        isGameFinished = true

        timer.cancel()
        soundHasil.start()
        showResultDialog()
    }

    private fun showResultDialog() {
        if (isFinishing) return

        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_hasil_levellll)
        dialog.setCancelable(false)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        val prefs = getSharedPreferences("LetsSinauPrefs", MODE_PRIVATE)

        val nama = prefs.getString("userName", "Pemain")
        dialog.findViewById<TextView>(R.id.txtUcapan)?.text =
            "Selamat $nama! ✨"

        dialog.findViewById<TextView>(R.id.txtNilai)?.text =
            "Nilai : $score"

        val imgMedal = dialog.findViewById<ImageView>(R.id.imgMedal)

        val pref = getSharedPreferences("USER_DATA", Context.MODE_PRIVATE)
        val editor = pref.edit()

        // logic untuk medal
        when {
            score == 100 -> {
                imgMedal?.setImageResource(R.drawable.gold4)

                editor.putBoolean("bronze_lv4", true)
                editor.putBoolean("silver_lv4", true)
                editor.putBoolean("gold_lv4", true)
                editor.apply()
            }

            score >= 70 -> {
                imgMedal?.setImageResource(R.drawable.silver4)

                editor.putBoolean("bronze_lv4", true)
                editor.putBoolean("silver_lv4", true)
                editor.apply()
            }

            score >= 40 -> {
                imgMedal?.setImageResource(R.drawable.bronze4)

                editor.putBoolean("bronze_lv4", true)
                editor.apply()
            }

            else -> {
                imgMedal?.setImageResource(R.drawable.bronze4)

                editor.putBoolean("bronze_lv4", true)
                editor.apply()
            }
        }

        dialog.findViewById<ImageButton>(R.id.btnOk)?.setOnClickListener {
            dialog.dismiss()
            finish()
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

    override fun onDestroy() {
        super.onDestroy()
        soundClick.release()
        soundBenar.release()
        soundHasil.release()
    }
}
