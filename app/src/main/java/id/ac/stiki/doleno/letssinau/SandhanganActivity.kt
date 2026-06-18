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

class SandhanganActivity : AppCompatActivity() {

    private var mediaPlayer: MediaPlayer? = null
    private lateinit var clickSound: MediaPlayer

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sandhangan)

        val grid = findViewById<GridLayout>(R.id.gridSandangan)

        // Init click sound
        clickSound = MediaPlayer.create(this, R.raw.allclick)

        // Loop semua ImageButton di GridLayout
        for (i in 0 until grid.childCount) {
            val item = grid.getChildAt(i)
            if (item is ImageButton) {
                item.setOnClickListener {
                    playClick()
                    handleSandhanganClick(item)
                }
            }
        }
    }

    private fun handleSandhanganClick(button: ImageButton) {
        val imageRes = button.drawable
        val audioRes = getAudioFromTag(button)
        showPopup(imageRes, audioRes)
    }

    private fun showPopup(drawable: Drawable, audioResId: Int) {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_sandhangan)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.setCancelable(false)

        val img = dialog.findViewById<ImageView>(R.id.imgSandhanganPopup)
        val btnClose = dialog.findViewById<ImageButton>(R.id.btnClose)

        img.setImageDrawable(drawable)

        // play untuk audio sandhangan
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

    // ================= AUDIO CLICK =================
    private fun playClick() {
        if (clickSound.isPlaying) clickSound.seekTo(0)
        clickSound.start()
    }

    // ================= TAG → AUDIO =================
    private fun getAudioFromTag(button: ImageButton): Int {
        return when (button.tag as String) {
            "suku" -> R.raw.suku
            "wulu" -> R.raw.wulu
            "pepet" -> R.raw.pepet
            "taling" -> R.raw.taling
            "talingtarong" -> R.raw.talingtarung
            "layar" -> R.raw.layar
            "cecak" -> R.raw.cecak
            "wignyan" -> R.raw.wignyan
            "pangkon" -> R.raw.pangkon
            "panyuku" -> R.raw.panyuku
            "pecerek" -> R.raw.pecerek
            "ckr" -> R.raw.cakra
            "ttp" -> R.raw.talingtarungpepet
            else -> R.raw.allclick
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        clickSound.release()
        mediaPlayer = null
    }
}
