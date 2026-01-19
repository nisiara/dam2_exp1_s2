package com.help.app.data.repository

import com.help.app.data.local.dao.BookingDao
import com.help.app.data.local.entities.BookingEntity
import kotlinx.coroutines.flow.Flow

class BookingRepository(private val bookingDao: BookingDao) {
  val allBookings: Flow<List<BookingEntity>> = bookingDao.getAllBookings()

  suspend fun insert(booking: BookingEntity) {
    bookingDao.insertBooking(booking)
  }

  suspend fun updateStatus(id: Int, completed: Boolean) {
    bookingDao.updateBookingStatus(id, completed)
  }
}
