package com.help.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.help.app.data.local.entities.BookingEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BookingDao {
  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertBooking(booking: BookingEntity)

  @Query("SELECT * FROM bookings ORDER BY dateMillis DESC")
  fun getAllBookings(): Flow<List<BookingEntity>>

  @Query("UPDATE bookings SET isCompleted = :completed WHERE id = :id")
  suspend fun updateBookingStatus(id: Int, completed: Boolean)
}
