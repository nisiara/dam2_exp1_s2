package com.help.app.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.help.app.data.local.dao.BookingDao
import com.help.app.data.local.entities.BookingEntity

@Database(entities = [BookingEntity::class], version = 1, exportSchema = false)
abstract class HelpDatabase : RoomDatabase() {
  abstract fun bookingDao(): BookingDao

  companion object {
    @Volatile
    private var INSTANCE: HelpDatabase? = null

    fun getDatabase(context: Context): HelpDatabase {
      return INSTANCE ?: synchronized(this) {
        val instance = Room.databaseBuilder(
          context.applicationContext,
          HelpDatabase::class.java,
          "help_database"
        ).build()
        INSTANCE = instance
        instance
      }
    }
  }
}
