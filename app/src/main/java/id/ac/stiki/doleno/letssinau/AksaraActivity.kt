package id.ac.stiki.doleno.letssinau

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

class AksaraActivity : AppCompatActivity() {

    // untuk suara
    private var mediaPlayer: MediaPlayer? = null

    // suara klik
    private lateinit var clickSound: MediaPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_aksara)

        val grid = findViewById<GridLayout>(R.id.gridAksara)

        // init klik
        clickSound = MediaPlayer.create(this, R.raw.allclick)

        // Loop semua ImageButton di GridLayout
        for (i in 0 until grid.childCount) {
            val item = grid.getChildAt(i)
            if (item is ImageButton) {
                item.setOnClickListener {
                    playClickSound()
                    handleAksaraClick(item)
                }
            }
        }
    }

    // bunyik klik
    private fun playClickSound() {
        if (clickSound.isPlaying) {
            clickSound.seekTo(0)
        }
        clickSound.start()
    }

    private fun handleAksaraClick(button: ImageButton) {
        val imageRes = button.drawable
        val audioRes = getAudioFromTag(button)

        showPopup(imageRes, audioRes)
    }

    private fun showPopup(drawable: Drawable, audioResId: Int) {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_aksara)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val img = dialog.findViewById<ImageView>(R.id.imgAksaraPopup)
        val btnClose = dialog.findViewById<ImageButton>(R.id.btnClose)

        img.setImageDrawable(drawable)

        // play audio untuk aksara
        mediaPlayer?.release()
        mediaPlayer = MediaPlayer.create(this, audioResId)
        mediaPlayer?.start()

        btnClose.setOnClickListener {
            playClickSound()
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
            "ho" -> R.raw.ho
            "no" -> R.raw.no
            "co" -> R.raw.co
            "ro" -> R.raw.ro
            "ko" -> R.raw.ko
            "do" -> R.raw.doo
            "to" -> R.raw.to
            "so" -> R.raw.so
            "wo" -> R.raw.wo
            "lo" -> R.raw.lo
            "po" -> R.raw.po
            "dho" -> R.raw.dho
            "jo" -> R.raw.jo
            "yo" -> R.raw.yo
            "nyo" -> R.raw.nyo
            "mo" -> R.raw.mo
            "go" -> R.raw.go
            "bo" -> R.raw.bo
            "tho" -> R.raw.tho
            "ngo" -> R.raw.ngo
            else -> R.raw.ho
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        mediaPlayer = null
        clickSound.release()
    }
}
