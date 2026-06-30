package id.ac.stiki.doleno.letssinau.dao

import android.content.Context
import id.ac.stiki.doleno.letssinau.database.DatabaseHelper
import id.ac.stiki.doleno.letssinau.model.Level5Question

class Level5Dao(context: Context) {

    private val dbHelper = DatabaseHelper(context)

    fun getAllQuestions(): MutableList<Level5Question> {

        val list = mutableListOf<Level5Question>()

        val db = dbHelper.readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM ${DatabaseHelper.TABLE_LEVEL5}",
            null
        )

        if (cursor.moveToFirst()) {

            do {

                list.add(

                    Level5Question(

                        cursor.getInt(
                            cursor.getColumnIndexOrThrow("id")
                        ),

                        cursor.getString(
                            cursor.getColumnIndexOrThrow("question_image")
                        ),

                        cursor.getString(
                            cursor.getColumnIndexOrThrow("answer")
                        )

                    )

                )

            } while (cursor.moveToNext())

        }

        cursor.close()
        db.close()

        return list

    }

}