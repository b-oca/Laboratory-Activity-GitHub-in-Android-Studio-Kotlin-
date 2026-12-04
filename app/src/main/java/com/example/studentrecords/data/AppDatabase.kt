package com.example.studentrecords.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities = [Student::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun studentDao(): StudentDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        private val seedCallback = object : Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                val sampleStudents = listOf(
                    Triple("Juan Dela Cruz", "BSIT", 2),
                    Triple("Maria Clara Santos", "BSCS", 3),
                    Triple("Jose Rizal Mercado", "BSIT", 4),
                    Triple("Ana Mae Reyes", "BSIS", 1),
                    Triple("Carlos Miguel Mendoza", "BSCpE", 3)
                )
                sampleStudents.forEach { (name, course, yearLevel) ->
                    db.execSQL(
                        "INSERT INTO students (name, course, yearLevel) VALUES (?, ?, ?)",
                        arrayOf<Any>(name, course, yearLevel)
                    )
                }
            }
        }

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "student_records.db"
                )
                    .addCallback(seedCallback)
                    .build()
                    .also { INSTANCE = it }
            }
    }
}
