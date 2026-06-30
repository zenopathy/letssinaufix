package id.ac.stiki.doleno.letssinau.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {

        const val DATABASE_NAME = "LetsSinau.db"
        const val DATABASE_VERSION = 1

        //========================
        // TABLE LEVEL 1
        //========================

        const val TABLE_LEVEL1 = "level1_questions"

        //========================
        // TABLE LEVEL 2
        //========================

        const val TABLE_LEVEL2 = "level2_questions"

        //========================
        // TABLE LEVEL 3
        //========================

        const val TABLE_LEVEL3 = "level3_questions"

        //========================
        // TABLE LEVEL 4
        //========================

        const val TABLE_LEVEL4 = "level4_questions"

        //========================
        // TABLE LEVEL 5
        //========================

        const val TABLE_LEVEL5 = "level5_questions"
    }

    override fun onCreate(db: SQLiteDatabase) {

        //----------------------------------
        // LEVEL 1
        //----------------------------------

        db.execSQL(
            """
            CREATE TABLE $TABLE_LEVEL1(
            
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            
            question_image TEXT,
            
            option1 TEXT,
            option2 TEXT,
            option3 TEXT,
            
            correct_answer TEXT
            
            )
            """.trimIndent()
        )

        //----------------------------------
        // LEVEL 2
        //----------------------------------

        db.execSQL(
            """
            CREATE TABLE $TABLE_LEVEL2(
            
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            
            question_image TEXT,
            
            answer TEXT
            
            )
            """.trimIndent()
        )

        //----------------------------------
        // LEVEL 3
        //----------------------------------

        db.execSQL(
            """
            CREATE TABLE $TABLE_LEVEL3(
            
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            
            question_text TEXT,
            
            answer_sequence TEXT
            
            )
            """.trimIndent()
        )

        db.execSQL(
            """
    CREATE TABLE $TABLE_LEVEL4(

        id INTEGER PRIMARY KEY AUTOINCREMENT,

        image_name TEXT

    )
    """.trimIndent()
        )

        //----------------------------------
        // LEVEL 5
        //----------------------------------

        db.execSQL(
            """
            CREATE TABLE $TABLE_LEVEL5(
            
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            
            question_image TEXT,
            
            answer TEXT
            
            )
            """.trimIndent()
        )

        //----------------------------------
        // INSERT DATA
        //----------------------------------

        insertLevel1(db)
        insertLevel2(db)
        insertLevel3(db)
        insertLevel4(db)
        insertLevel5(db)
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {

        db.execSQL("DROP TABLE IF EXISTS $TABLE_LEVEL1")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_LEVEL2")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_LEVEL3")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_LEVEL4")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_LEVEL5")

        onCreate(db)
    }

    //=========================================================
    // LEVEL 1
    //=========================================================

    private fun insertLevel1(db: SQLiteDatabase) {

        val data = listOf(

            arrayOf("soalsatu","jha","jla","jta","jha"),
            arrayOf("soaldua","jna","jda","jka","jka"),
            arrayOf("soaltiga","jpa","jda","jma","jda"),
            arrayOf("soalempat","jwa","jha","jnga","jwa"),
            arrayOf("soallima","jla","jpa","jga","jpa"),
            arrayOf("soalenam","jma","jta","jga","jma"),
            arrayOf("soaltujuh","jdha","jna","jha","jha"),
            arrayOf("soaldelapan","jsa","jla","jma","jla"),
            arrayOf("soalsembilan","jca","jja","jya","jca"),
            arrayOf("soalsepuluh","jtha","jta","jma","jta"),
            arrayOf("soalsebelas","jsa","jka","jpa","jsa"),
            arrayOf("soalduabelas","jya","jga","jja","jja"),
            arrayOf("soaltigabelas","jsa","jya","jda","jya"),
            arrayOf("soalempatbelas","jnya","jra","jba","jnya"),
            arrayOf("soallimabelas","jla","jba","jta","jba")

        )

        data.forEach {

            val values = ContentValues()

            values.put("question_image", it[0])
            values.put("option1", it[1])
            values.put("option2", it[2])
            values.put("option3", it[3])
            values.put("correct_answer", it[4])

            db.insert(TABLE_LEVEL1, null, values)
        }

    }

    //=========================================================
    // LEVEL 2
    //=========================================================

    private fun insertLevel2(db: SQLiteDatabase) {

        val data = listOf(

            arrayOf("soall1","hanaca"),
            arrayOf("soall2","canaha"),
            arrayOf("soall3","nahaca"),
            arrayOf("soall4","lawasa"),
            arrayOf("soall5","sawala"),
            arrayOf("soall6","dadawa"),
            arrayOf("soall7","jayanya"),
            arrayOf("soall8","mathatha"),
            arrayOf("soall9","thangatha"),
            arrayOf("soall10","ngabatha"),
            arrayOf("soall11","nyamatha"),
            arrayOf("soall12","dajaya"),
            arrayOf("soall13","caraka"),
            arrayOf("soall14","kanaka"),
            arrayOf("soall15","matata")

        )

        data.forEach {

            val values = ContentValues()

            values.put("question_image", it[0])
            values.put("answer", it[1])

            db.insert(TABLE_LEVEL2, null, values)

        }

    }

    //=========================================================
    // LEVEL 3
    //=========================================================

    private fun insertLevel3(db: SQLiteDatabase) {

        val data = listOf(

            arrayOf("JAYANYA","ja ya nya"),
            arrayOf("RABASA","ra ba sa"),
            arrayOf("RAMAYANA","ra ma ya na"),
            arrayOf("BANANA","ba na na"),
            arrayOf("KAYANA","ka ya na"),
            arrayOf("DAKATA","da ka ta"),
            arrayOf("BATHARA","ba tha ra"),
            arrayOf("NAMARA","na ma ra"),
            arrayOf("SAPAJAYA","sa pa ja ya"),
            arrayOf("WAYALARA","wa ya la ra"),
            arrayOf("PASAJA","pa sa ja"),
            arrayOf("JANABA","ja na ba"),
            arrayOf("BAYATHA","ba ya tha"),
            arrayOf("KANA","ka na"),
            arrayOf("NYAWA","nya wa")

        )

        data.forEach {

            val values = ContentValues()

            values.put("question_text", it[0])
            values.put("answer_sequence", it[1])

            db.insert(TABLE_LEVEL3, null, values)

        }

    }

    //=========================================================
    // LEVEL 4
    //=========================================================

    private fun insertLevel4(db: SQLiteDatabase) {

        val data = listOf(

            "ha",
            "na",
            "ca",
            "ra",
            "ka",
            "da",
            "ta",
            "sa",
            "wa",
            "la"

        )

        data.forEach {

            val values = ContentValues()

            values.put("image_name", it)

            db.insert(TABLE_LEVEL4, null, values)

        }

    }

    //=========================================================
    // LEVEL 5
    //=========================================================

    private fun insertLevel5(db: SQLiteDatabase) {

        val data = listOf(

            arrayOf("nusa","nusa"),
            arrayOf("bawa","bawa"),
            arrayOf("bata","bata"),
            arrayOf("dara","dara"),
            arrayOf("gama","gama"),
            arrayOf("lama","lama"),
            arrayOf("rasa","rasa"),
            arrayOf("saka","saka"),
            arrayOf("kuda","kuda"),
            arrayOf("podo","podo"),
            arrayOf("hono","hono"),
            arrayOf("cara","cara"),
            arrayOf("jaga","jaga"),
            arrayOf("tata","tata"),
            arrayOf("wana","wana")

        )

        data.forEach {

            val values = ContentValues()

            values.put("question_image", it[0])
            values.put("answer", it[1])

            db.insert(TABLE_LEVEL5, null, values)

        }

    }

}