package com.help.app.presentation.screens.summary

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.help.app.data.local.database.HelpDatabase
import com.help.app.data.local.entities.BookingEntity
import com.help.app.data.repository.BookingRepository
import com.help.app.data.repository.ServiceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SummaryUiState(
  val service: com.help.app.data.model.Service? = null,
  val dateMillis: Long = 0L,
  val hour: Int = 0,
  val minute: Int = 0,
  val basePrice: Double = 0.0,
  val extraCharge: Double = 0.0,
  val totalPrice: Double = 0.0,
  val isSaved: Boolean = false
)

class SummaryViewModel(application: Application) : AndroidViewModel(application) {
  private val _uiState = MutableStateFlow(SummaryUiState())
  val uiState: StateFlow<SummaryUiState> = _uiState.asStateFlow()

  private val repository: BookingRepository

  init {
    val database = HelpDatabase.getDatabase(application)
    repository = BookingRepository(database.bookingDao())
  }

  fun initSummary(serviceId: String?, dateMillis: Long, hour: Int, minute: Int) {
    val service = ServiceRepository.getServiceById(serviceId)
    service?.let {
      val hasExtraCharge = hour >= 19
      val extra = if (hasExtraCharge) it.basePrice * 0.15 else 0.0
      val total = it.basePrice + extra

      _uiState.update { currentState ->
        currentState.copy(
          service = it,
          dateMillis = dateMillis,
          hour = hour,
          minute = minute,
          basePrice = it.basePrice,
          extraCharge = extra,
          totalPrice = total
        )
      }

      // Guardamos automáticamente en la base de datos
      saveBooking(it.name, dateMillis, hour, minute, total)
    }
  }

  private fun saveBooking(name: String, date: Long, h: Int, m: Int, price: Double) {
    viewModelScope.launch {
      repository.insert(
        BookingEntity(
          serviceId = "", // Podrías pasar el ID real si lo necesitas
          serviceName = name,
          dateMillis = date,
          hour = h,
          minute = m,
          totalPrice = price
        )
      )
      _uiState.update { it.copy(isSaved = true) }
    }
  }
}
