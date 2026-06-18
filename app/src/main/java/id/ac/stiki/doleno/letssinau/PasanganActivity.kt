package id.ac.stiki.doleno.letssinau
import android.annotation.SuppressLint
import android.app.Dialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.graphics.drawable.Drawable
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.GridLayout
import android.widget.ImageButton
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class PasanganActivity : AppCompatActivity() {

    // declare audio
    private var mediaPlayer: MediaPlayer? = null
    private lateinit var soundClick: MediaPlayer

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pasangan)

        val grid = findViewById<GridLayout>(R.id.gridPasangan)

        // init sound
        soundClick = MediaPlayer.create(this, R.raw.allclick)

        // loop button
        for (i in 0 until grid.childCount) {
            val item = grid.getChildAt(i)
            if (item is ImageButton) {
                item.setOnClickListener {
                    playClick()
                    handlePasanganClick(item)
                }
            }
        }
    }

    private fun handlePasanganClick(button: ImageButton) {
        val imageRes = button.drawable
        val audioRes = getAudioFromTag(button)
        showPopup(imageRes, audioRes)
    }

    private fun showPopup(drawable: Drawable, audioResId: Int) {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_pasangan)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.setCancelable(false)

        val img = dialog.findViewById<ImageView>(R.id.imgPasanganPopup)
        val btnClose = dialog.findViewById<ImageButton>(R.id.btnClose)

        img.setImageDrawable(drawable)

        // play audio
        mediaPlayer?.release()
        mediaPlayer = MediaPlayer.create(this, audioResId)
        mediaPlayer?.start()

        btnClose.setOnClickListener {
            playClick()
            mediaPlayer?.stop()
            mediaPlayer?.release()
            mediaPlayer = null
            dialog.dismiss()
        }

        dialog.setOnDismissListener {
            mediaPlayer?.release()
            mediaPlayer = null
        }

        dialog.show()
    }

    private fun getAudioFromTag(button: ImageButton): Int {
        return when (button.tag as String) {
            "ho" -> R.raw.pho
            "no" -> R.raw.pno
            "co" -> R.raw.pco
            "ro" -> R.raw.pro
            "ko" -> R.raw.pko
            "do" -> R.raw.pdo
            "to" -> R.raw.pto
            "so" -> R.raw.pso
            "wo" -> R.raw.pwo
            "lo" -> R.raw.plo
            "po" -> R.raw.ppo
            "dho" -> R.raw.pdho
            "jo" -> R.raw.pjo
            "yo" -> R.raw.pyo
            "nyo" -> R.raw.pnyo
            "mo" -> R.raw.pmo
            "go" -> R.raw.pgo
            "bo" -> R.raw.pbo
            "tho" -> R.raw.ptho
            "ngo" -> R.raw.pngo
            else -> R.raw.pho
        }
    }

    // click suara
    private fun playClick() {
        if (soundClick.isPlaying) soundClick.seekTo(0)
        soundClick.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        soundClick.release()
        mediaPlayer = null
    }
}
