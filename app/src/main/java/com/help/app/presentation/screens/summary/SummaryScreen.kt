package com.help.app.presentation.screens.summary

import HelpTopBar
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.help.app.presentation.composables.convertMillisToDate


@ExperimentalMaterial3Api
@Composable
fun SummaryScreen(
  serviceId: String?,
  dateMillis: Long,
  hour: Int,
  minute: Int,
  onBackClick: () -> Unit = {},
  onFinish: () -> Unit = {},
  viewModel: SummaryViewModel = viewModel()
) {
  val uiState by viewModel.uiState.collectAsState()

  LaunchedEffect(Unit) {
    viewModel.initSummary(serviceId, dateMillis, hour, minute)
  }

  Scaffold(
    topBar = { HelpTopBar(title = "Resumen de reserva", onBackClick = onBackClick) }
  ) { innerPadding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
        .padding(24.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      Text(
        text = "¡Reserva Lista!",
        style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.Black,
        color = MaterialTheme.colorScheme.primary
      )

      Text(
        text = "Revisa los detalles de tu próximo servicio:",
        style = MaterialTheme.typography.bodyLarge
      )

      Spacer(modifier = Modifier.height(8.dp))

      // Tarjeta de detalles
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        SummaryItem("Servicio", uiState.service?.name ?: "")
        SummaryItem("Fecha", convertMillisToDate(uiState.dateMillis))
        SummaryItem("Hora", String.format("%02d:%02d hrs", uiState.hour, uiState.minute))

        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

        SummaryItem("Precio Base", "$${uiState.basePrice.toInt()}")
        if (uiState.extraCharge > 0) {
          SummaryItem("Recargo (19:00+)", "$${uiState.extraCharge.toInt()}", isError = true)
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Text(
            "Total a pagar",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
          )
          Text(
            "$${uiState.totalPrice.toInt()}",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Black,
            color = MaterialTheme.colorScheme.primary
          )
        }
      }

      Spacer(modifier = Modifier.weight(1f))

      Button(
        onClick = onFinish,
        modifier = Modifier
          .fillMaxWidth()
          .height(56.dp)
      ) {
        Text("Finalizar y volver al Inicio")
      }
    }
  }
}

@Composable
fun SummaryItem(label: String, value: String, isError: Boolean = false) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween
  ) {
    Text(text = label, style = MaterialTheme.typography.bodyMedium)
    Text(
      text = value,
      style = MaterialTheme.typography.bodyLarge,
      fontWeight = FontWeight.Bold,
      color = if (isError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
    )
  }
}
