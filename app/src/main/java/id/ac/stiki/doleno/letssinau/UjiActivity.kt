package id.ac.stiki.doleno.letssinau
import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class UjiActivity : AppCompatActivity() {

    private lateinit var lvSatu: ImageButton
    private lateinit var lvDua: ImageButton
    private lateinit var lvTiga: ImageButton
    private lateinit var lvEmpat: ImageButton
    private lateinit var lvLima: ImageButton

    private lateinit var clickSound: MediaPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_uji)

        // ================= INIT VIEW =================
        lvSatu = findViewById(R.id.lvSatu)
        lvDua = findViewById(R.id.lvDua)
        lvTiga = findViewById(R.id.lvTiga)
        lvEmpat = findViewById(R.id.lvEmpat)
        lvLima = findViewById(R.id.lvLima)

        // ================= INIT AUDIO CLICK =================
        clickSound = MediaPlayer.create(this, R.raw.allclick)

        // ================= CLICK HANDLER =================
        lvSatu.setOnClickListener {
            playClick()
            startActivity(Intent(this, LevelSatu::class.java))
        }

        lvDua.setOnClickListener {
            playClick()
            startActivity(Intent(this, LevelDua::class.java))
        }

        lvTiga.setOnClickListener {
            playClick()
            startActivity(Intent(this, LevelTiga::class.java))
        }

        lvEmpat.setOnClickListener {
            playClick()
            startActivity(Intent(this, LevelEmpat::class.java))
        }

        lvLima.setOnClickListener {
            playClick()
            startActivity(Intent(this, LevelLima::class.java))
        }
    }

    // ================= PLAY CLICK =================
    private fun playClick() {
        if (clickSound.isPlaying) clickSound.seekTo(0)
        clickSound.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        clickSound.release()
    }
}
