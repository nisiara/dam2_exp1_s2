package com.help.app.presentation.composables

import android.icu.text.SimpleDateFormat
import android.icu.util.TimeZone
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.waitForUpOrCancellation
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import java.util.Date
import java.util.Locale

fun convertMillisToDate(millis: Long): String {
  val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
  formatter.timeZone = TimeZone.getTimeZone("UTC")
  return formatter.format(Date(millis))
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarBooking(
  selectedDateMillis: Long?,
  onDateSelected: (Long?) -> Unit,
  modifier: Modifier = Modifier
) {
  var showDatePicker by remember { mutableStateOf(false) }

  // Validación: Solo permitir hoy en adelante
  val datePickerState = rememberDatePickerState(
    selectableDates = object : SelectableDates {
      override fun isSelectableDate(utcTimeMillis: Long): Boolean {
        val today = System.currentTimeMillis() - 86400000 // Buffer de un día
        return utcTimeMillis >= today
      }
    }
  )

  val selectedDateText = selectedDateMillis?.let { convertMillisToDate(it) } ?: ""

  OutlinedTextField(
    value = selectedDateText,
    onValueChange = { },
    label = { Text("Fecha de reserva") },
    readOnly = true,
    trailingIcon = {
      Icon(Icons.Default.DateRange, contentDescription = "Select Date")
    },
    modifier = modifier
      .fillMaxWidth()
      .pointerInput(selectedDateText) {
        awaitEachGesture {
          awaitFirstDown(pass = PointerEventPass.Initial)
          val up = waitForUpOrCancellation(pass = PointerEventPass.Initial)
          if (up != null) {
            showDatePicker = true
          }
        }
      }
  )

  if (showDatePicker) {
    DatePickerDialog(
      onDismissRequest = { showDatePicker = false },
      confirmButton = {
        TextButton(onClick = {
          onDateSelected(datePickerState.selectedDateMillis)
          showDatePicker = false
        }) {
          Text("OK")
        }
      },
      dismissButton = {
        TextButton(onClick = { showDatePicker = false }) {
          Text("Cancelar")
        }
      }
    ) {
      DatePicker(state = datePickerState)
    }
  }
}
