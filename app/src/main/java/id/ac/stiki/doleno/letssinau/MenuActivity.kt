package id.ac.stiki.doleno.letssinau
import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.drawable.toDrawable

class MenuActivity : AppCompatActivity() {

    private lateinit var btnProfile: ImageButton
    private lateinit var btnAksara: ImageButton
    private lateinit var btnPasangan: ImageButton
    private lateinit var btnSandhangan: ImageButton
    private lateinit var btnUji: ImageButton
    private lateinit var btnGalery: ImageButton
    private lateinit var btnMusic: ImageButton

    // Background Music
    private var mediaPlayer: MediaPlayer? = null
    private var isMusicPlaying = false

    // Click Sound
    private lateinit var clickSound: MediaPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        // awal
        val prefs = getSharedPreferences("LetsSinauPrefs", MODE_PRIVATE)
        val isFirstLaunch = prefs.getBoolean("isFirstLaunch", true)

        if (isFirstLaunch) {
            showFirstTimePopup()
            prefs.edit().putBoolean("isFirstLaunch", false).apply()
        }

        // init view
        btnProfile = findViewById(R.id.btnProfile)
        btnAksara = findViewById(R.id.btnAksara)
        btnPasangan = findViewById(R.id.btnPasangan)
        btnSandhangan = findViewById(R.id.btnSandhangan)
        btnUji = findViewById(R.id.btnUji)
        btnGalery = findViewById(R.id.btnGalery)
        btnMusic = findViewById(R.id.btnMusic)

        // click suara
        clickSound = MediaPlayer.create(this, R.raw.allclick)

        // menu
        btnProfile.setOnClickListener {
            playClickSound()
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        btnAksara.setOnClickListener {
            playClickSound()
            startActivity(Intent(this, AksaraActivity::class.java))
        }

        btnPasangan.setOnClickListener {
            playClickSound()
            startActivity(Intent(this, PasanganActivity::class.java))
        }

        btnSandhangan.setOnClickListener {
            playClickSound()
            startActivity(Intent(this, SandhanganActivity::class.java))
        }

        btnUji.setOnClickListener {
            playClickSound()
            startActivity(Intent(this, UjiActivity::class.java))
        }

        btnGalery.setOnClickListener {
            playClickSound()
            startActivity(Intent(this, GaleryActivity::class.java))
        }

        btnMusic.setOnClickListener {
            playClickSound()
            toggleMusic()
        }
    }

    // function click
    private fun playClickSound() {
        if (clickSound.isPlaying) {
            clickSound.seekTo(0)
        }
        clickSound.start()
    }

    // popup awal
    private fun showFirstTimePopup() {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_first_time)
        dialog.window?.setBackgroundDrawable(Color.TRANSPARENT.toDrawable())
        dialog.setCancelable(false)

        val btnOk = dialog.findViewById<ImageButton>(R.id.btnOk)
        btnOk.setOnClickListener {
            playClickSound()
            dialog.dismiss()
        }

        dialog.show()
    }

    // function musik
    private fun toggleMusic() {
        if (!isMusicPlaying) {
            mediaPlayer = MediaPlayer.create(this, R.raw.audio_file)
            mediaPlayer?.isLooping = true
            mediaPlayer?.start()
            isMusicPlaying = true

            // 🔊 UBAH KE ICON ON
            btnMusic.setImageResource(R.drawable.on)

        } else {
            mediaPlayer?.stop()
            mediaPlayer?.release()
            mediaPlayer = null
            isMusicPlaying = false

            // 🔇 UBAH KE ICON OFF
            btnMusic.setImageResource(R.drawable.off)
        }
    }

    // ================= LIFECYCLE =================
    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        mediaPlayer = null

        clickSound.release()
    }
}