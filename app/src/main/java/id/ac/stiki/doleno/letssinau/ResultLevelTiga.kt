package id.ac.stiki.doleno.letssinau
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultLevelTiga : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result_level_tiga)

        val txtNama = findViewById<TextView>(R.id.txtNama)
        val txtBenar = findViewById<TextView>(R.id.txtBenar)
        val txtSalah = findViewById<TextView>(R.id.txtSalah)
        val txtNilai = findViewById<TextView>(R.id.txtNilai)
        val imgBadge = findViewById<ImageView>(R.id.imgMedal)

        val benar = intent.getIntExtra("BENAR", 0)
        val salah = intent.getIntExtra("SALAH", 0)
        val nilai = benar * 100 / 15

        val prefs = getSharedPreferences("USER_DATA", MODE_PRIVATE)
        val namaUser = prefs.getString("nama_user", "Siswa")

        txtNama.text = "Selamat $namaUser!"
        txtBenar.text = "Benar : $benar"
        txtSalah.text = "Salah : $salah"
        txtNilai.text = "Nilai : $nilai"

        val editor = prefs.edit()

        // logic medal level 3
        when {
            benar == 15 -> {
                imgBadge.setImageResource(R.drawable.gold3)
                editor.putBoolean("gold_lv3", true)
            }
            benar > 5 -> {
                imgBadge.setImageResource(R.drawable.silver3)
                editor.putBoolean("silver_lv3", true)
            }
            else -> {
                imgBadge.setImageResource(R.drawable.bronze3)
                editor.putBoolean("bronze_lv3", true)
            }
        }

        editor.apply()
    }
}
