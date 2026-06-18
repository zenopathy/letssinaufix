package id.ac.stiki.doleno.letssinau
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import android.app.Dialog
import android.widget.TextView
import android.widget.Button

class GaleryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_galery)

        val prefs = getSharedPreferences("USER_DATA", MODE_PRIVATE)

        // medal untuk level 1
        showMedal(prefs,
            R.id.bronzeLv1,
            R.id.silverLv1,
            R.id.goldLv1,
            "bronze_lv1",
            "silver_lv1",
            "gold_lv1"
        )

        // medal untuk level 2
        showMedal(prefs,
            R.id.bronzeLv2,
            R.id.silverLv2,
            R.id.goldLv2,
            "bronze_lv2",
            "silver_lv2",
            "gold_lv2"
        )

        // medal untuk level 3
        showMedal(prefs,
            R.id.bronzeLv3,
            R.id.silverLv3,
            R.id.goldLv3,
            "bronze_lv3",
            "silver_lv3",
            "gold_lv3"
        )

        // medal untuk level 4
        showMedal(prefs,
            R.id.bronzeLv4,
            R.id.silverLv4,
            R.id.goldLv4,
            "bronze_lv4",
            "silver_lv4",
            "gold_lv4"
        )

        // medal untuk level 5
        showMedal(
            prefs,
            R.id.bronzeLv5,
            R.id.silverLv5,
            R.id.goldLv5,
            "bronze_lv5",
            "silver_lv5",
            "gold_lv5"
        )
    }

    private fun showMedal(
        prefs: android.content.SharedPreferences,
        bronzeId: Int,
        silverId: Int,
        goldId: Int,
        bronzeKey: String,
        silverKey: String,
        goldKey: String
    ) {

        val bronze = findViewById<ImageView>(bronzeId)
        val silver = findViewById<ImageView>(silverId)
        val gold   = findViewById<ImageView>(goldId)

        val level = bronzeKey.takeLast(1).toInt()

        // ambil gambar sesuai level
        val bronzeImg = resources.getIdentifier("bronze$level", "drawable", packageName)
        val silverImg = resources.getIdentifier("silver$level", "drawable", packageName)
        val goldImg   = resources.getIdentifier("gold$level", "drawable", packageName)

        // BRONZE
        if (prefs.getBoolean(bronzeKey, false)) {
            bronze.visibility = View.VISIBLE
            bronze.setOnClickListener {
                showMedalPopup(bronzeImg, level, "Bronze")
            }
        }

        // SILVER
        if (prefs.getBoolean(silverKey, false)) {
            silver.visibility = View.VISIBLE
            silver.setOnClickListener {
                showMedalPopup(silverImg, level, "Silver")
            }
        }

        // GOLD
        if (prefs.getBoolean(goldKey, false)) {
            gold.visibility = View.VISIBLE
            gold.setOnClickListener {
                showMedalPopup(goldImg, level, "Gold")
            }
        }
    }


    private fun showMedalPopup(
        medalImage: Int,
        level: Int,
        tipe: String
    ) {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_medal_detail)
        dialog.setCancelable(true)

        val img = dialog.findViewById<ImageView>(R.id.imgMedalDetail)
        val title = dialog.findViewById<TextView>(R.id.txtMedalTitle)
        val usernameTxt = dialog.findViewById<TextView>(R.id.txtUsername)
        val desc = dialog.findViewById<TextView>(R.id.txtMedalDesc)
        val btnClose = dialog.findViewById<Button>(R.id.btnClose)

        // AMBIL USERNAME (FIX SESUAI PROFILE)
        val prefs = getSharedPreferences("LetsSinauPrefs", MODE_PRIVATE)
        val username = prefs.getString("userName", "Player")

        img.setImageResource(medalImage)

        title.text = "Medal Level $level - $tipe"

        // Tampilkan nama
        usernameTxt.text = "Diperoleh oleh: $username"

        desc.text = when (tipe) {
            "Gold" -> "Kamu berhasil menyelesaikan level ini dengan nilai sempurna!"
            "Silver" -> "Kerja bagus! Kamu hampir mencapai nilai tertinggi!"
            "Bronze" -> "Tetap semangat! Kamu sudah menyelesaikan level ini!"
            else -> ""
        }

        btnClose.setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }


    // ================= NAVIGATION =================
    private fun goToMenu() {
        val intent = Intent(this, MenuActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
        finish()
    }
}
