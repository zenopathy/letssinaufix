package id.ac.stiki.doleno.letssinau.dao

import android.content.Context
import id.ac.stiki.doleno.letssinau.database.DatabaseHelper
import id.ac.stiki.doleno.letssinau.model.Level3Question

class Level3Dao(context: Context) {

    private val dbHelper = DatabaseHelper(context)

    fun getAllQuestions(): MutableList<Level3Question> {

        val list = mutableListOf<Level3Question>()

        val db = dbHelper.readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM ${DatabaseHelper.TABLE_LEVEL3}",
            null
        )

        if (cursor.moveToFirst()) {

            do {

                list.add(

                    Level3Question(

                        cursor.getInt(
                            cursor.getColumnIndexOrThrow("id")
                        ),

                        cursor.getString(
                            cursor.getColumnIndexOrThrow("question_text")
                        ),

                        cursor.getString(
                            cursor.getColumnIndexOrThrow("answer_sequence")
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