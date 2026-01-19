package com.help.app.presentation.composables

import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.waitForUpOrCancellation
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimeBooking(
  hour: Int,
  minute: Int,
  onTimeSelected: (Int, Int) -> Unit,
  modifier: Modifier = Modifier
) {
  var showTimePicker by remember { mutableStateOf(false) }
  val timePickerState = rememberTimePickerState(
    initialHour = hour,
    initialMinute = minute,
    is24Hour = true
  )

  val selectedTimeText = String.format("%02d:%02d", hour, minute)

  OutlinedTextField(
    value = selectedTimeText,
    onValueChange = { },
    label = { Text("Hora de reserva") },
    readOnly = true,
    trailingIcon = {
      Icon(Icons.Default.AccessTime, contentDescription = "Select Time")
    },
    modifier = modifier
      .fillMaxWidth()
      .pointerInput(selectedTimeText) {
        awaitEachGesture {
          awaitFirstDown(pass = PointerEventPass.Initial)
          val up = waitForUpOrCancellation(pass = PointerEventPass.Initial)
          if (up != null) {
            showTimePicker = true
          }
        }
      }
  )

  if (showTimePicker) {
    BasicAlertDialog(onDismissRequest = { showTimePicker = false }) {
      Surface(
        shape = MaterialTheme.shapes.extraLarge,
        tonalElevation = 6.dp,
        modifier = Modifier.padding(16.dp)
      ) {
        Column(
          modifier = Modifier.padding(24.dp),
          horizontalAlignment = Alignment.CenterHorizontally
        ) {
          Text(
            text = "Seleccionar hora",
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.align(Alignment.Start)
          )
          Spacer(modifier = Modifier.height(20.dp))
          TimePicker(state = timePickerState)
          Spacer(modifier = Modifier.height(20.dp))
          Column(modifier = Modifier.align(Alignment.End)) {
            TextButton(onClick = {
              onTimeSelected(timePickerState.hour, timePickerState.minute)
              showTimePicker = false
            }) {
              Text("OK")
            }
          }
        }
      }
    }
  }
}
