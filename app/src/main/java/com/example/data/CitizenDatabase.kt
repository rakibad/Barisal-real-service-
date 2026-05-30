package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [NewsArticle::class, CitizenReport::class, BloodDonor::class, PinnedAlert::class], version = 1, exportSchema = false)
abstract class CitizenDatabase : RoomDatabase() {
    abstract fun citizenDao(): CitizenDao

    companion object {
        @Volatile
        private var INSTANCE: CitizenDatabase? = null

        fun getDatabase(context: Context): CitizenDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    CitizenDatabase::class.java,
                    "citizen_service_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
