package id.ac.stiki.doleno.letssinau
import android.os.Bundle
import android.app.Activity
import android.content.Intent
import android.view.Window
import id.ac.stiki.doleno.letssinau.database.DatabaseHelper

class Splash : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = DatabaseHelper(this)
        db.writableDatabase
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        setContentView(R.layout.activity_splash)
        val timer: Thread = object : Thread() {
            override fun run() {
                try {
                    sleep(4000)
                } catch (e: InterruptedException) {
                    e.printStackTrace()
                } finally {
                    finish()
                    val m = Intent(this@Splash,
                        MenuActivity::class.java)
                    startActivityForResult(m, 0)
                }
            }
        }
        timer.start()
    }
}