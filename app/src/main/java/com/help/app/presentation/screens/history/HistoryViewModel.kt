package com.help.app.presentation.screens.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.help.app.data.local.entities.BookingEntity
import com.help.app.data.repository.BookingRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class HistoryViewModel(private val repository: BookingRepository) : ViewModel() {

  val scheduledBookings: Flow<List<BookingEntity>> = repository.allBookings.map { bookings ->
    bookings.filter { !it.isCompleted }
  }

  val completedBookings: Flow<List<BookingEntity>> = repository.allBookings.map { bookings ->
    bookings.filter { it.isCompleted }
  }

  fun markAsCompleted(booking: BookingEntity) {
    viewModelScope.launch {
      repository.updateStatus(booking.id, true)
    }
  }
}

class HistoryViewModelFactory(private val repository: BookingRepository) : ViewModelProvider.Factory {
  override fun <T : ViewModel> create(modelClass: Class<T>): T {
    if (modelClass.isAssignableFrom(HistoryViewModel::class.java)) {
      @Suppress("UNCHECKED_CAST")
      return HistoryViewModel(repository) as T
    }
    throw IllegalArgumentException("Unknown ViewModel class")
  }
}
