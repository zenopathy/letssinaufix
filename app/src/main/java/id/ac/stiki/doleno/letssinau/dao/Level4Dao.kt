package id.ac.stiki.doleno.letssinau.dao

import android.content.Context
import id.ac.stiki.doleno.letssinau.database.DatabaseHelper
import id.ac.stiki.doleno.letssinau.model.Level4Question

class Level4Dao(context: Context) {

    private val dbHelper = DatabaseHelper(context)

    fun getAllCards(): MutableList<Level4Question> {

        val list = mutableListOf<Level4Question>()

        val db = dbHelper.readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM ${DatabaseHelper.TABLE_LEVEL4}",
            null
        )

        if (cursor.moveToFirst()) {

            do {

                list.add(

                    Level4Question(

                        cursor.getInt(0),

                        cursor.getString(1)

                    )

                )

            } while (cursor.moveToNext())

        }

        cursor.close()

        db.close()

        return list

    }

}