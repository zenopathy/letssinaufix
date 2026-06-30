package id.ac.stiki.doleno.letssinau.dao

import android.content.Context
import id.ac.stiki.doleno.letssinau.database.DatabaseHelper
import id.ac.stiki.doleno.letssinau.model.Level1Question

class Level1Dao(context: Context) {

    private val dbHelper = DatabaseHelper(context)

    fun getAllQuestions(): MutableList<Level1Question> {

        val list = mutableListOf<Level1Question>()

        val db = dbHelper.readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM ${DatabaseHelper.TABLE_LEVEL1}",
            null
        )

        if (cursor.moveToFirst()) {

            do {

                val question = Level1Question(

                    id = cursor.getInt(
                        cursor.getColumnIndexOrThrow("id")
                    ),

                    questionImage = cursor.getString(
                        cursor.getColumnIndexOrThrow("question_image")
                    ),

                    option1 = cursor.getString(
                        cursor.getColumnIndexOrThrow("option1")
                    ),

                    option2 = cursor.getString(
                        cursor.getColumnIndexOrThrow("option2")
                    ),

                    option3 = cursor.getString(
                        cursor.getColumnIndexOrThrow("option3")
                    ),

                    correctAnswer = cursor.getString(
                        cursor.getColumnIndexOrThrow("correct_answer")
                    )

                )

                list.add(question)

            } while (cursor.moveToNext())

        }

        cursor.close()

        db.close()

        return list

    }

}