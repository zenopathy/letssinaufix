package id.ac.stiki.doleno.letssinau
import android.annotation.SuppressLint
import android.app.Dialog
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    // declare audio
    private lateinit var soundClick: MediaPlayer

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)

        val edtNama = findViewById<EditText>(R.id.edtNama)
        val btnSimpan = findViewById<ImageButton>(R.id.btnSimpan)

        // init sound
        soundClick = MediaPlayer.create(this, R.raw.allclick)

        val prefs = getSharedPreferences("LetsSinauPrefs", MODE_PRIVATE)

        // tampilkan nama jika sudah pernah disimpan
        edtNama.setText(prefs.getString("userName", ""))

        btnSimpan.setOnClickListener {
            playClick()

            val nama = edtNama.text.toString().trim()
            if (nama.isEmpty()) {
                edtNama.error = "Nama wajib diisi"
                return@setOnClickListener
            }

            // SIMPAN NAMA
            prefs.edit()
                .putString("userName", nama)
                .apply()

            // TAMPILKAN POPUP BERHASIL
            showSuccessPopup()
        }
    }

    private fun showSuccessPopup() {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_success_name)
        dialog.setCancelable(false)

        val btnOk = dialog.findViewById<ImageButton>(R.id.btnOk)
        btnOk.setOnClickListener {
            playClick()
            dialog.dismiss()
            finish() // kembali ke Menu
        }

        dialog.show()
    }

    // click sound
    private fun playClick() {
        if (soundClick.isPlaying) soundClick.seekTo(0)
        soundClick.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        soundClick.release()
    }
}
