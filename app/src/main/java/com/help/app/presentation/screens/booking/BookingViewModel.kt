package com.help.app.presentation.screens.booking

import androidx.lifecycle.ViewModel
import com.help.app.data.model.Service
import com.help.app.data.repository.ServiceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class BookingUiState(
  val service: Service? = null,
  val selectedDateMillis: Long? = null,
  val selectedHour: Int = 12,
  val selectedMinute: Int = 0,
  val basePrice: Double = 0.0,
  val extraCharge: Double = 0.0,
  val totalPrice: Double = 0.0
)

class BookingViewModel : ViewModel() {
  private val _uiState = MutableStateFlow(BookingUiState())
  val uiState: StateFlow<BookingUiState> = _uiState.asStateFlow()

  fun loadService(serviceId: String?) {
    val service = ServiceRepository.getServiceById(serviceId)
    service?.let {
      _uiState.update { currentState ->
        currentState.copy(
          service = it,
          basePrice = it.basePrice,
          totalPrice = it.basePrice
        )
      }
      calculateTotal()
    }
  }

  fun onDateSelected(millis: Long?) {
    _uiState.update { it.copy(selectedDateMillis = millis) }
  }

  fun onTimeSelected(hour: Int, minute: Int) {
    _uiState.update { it.copy(selectedHour = hour, selectedMinute = minute) }
    calculateTotal()
  }

  private fun calculateTotal() {
    _uiState.update { currentState ->
      val hasExtraCharge = currentState.selectedHour >= 19
      val extra = if (hasExtraCharge) currentState.basePrice * 0.15 else 0.0
      currentState.copy(
        extraCharge = extra,
        totalPrice = currentState.basePrice + extra
      )
    }
  }
}
