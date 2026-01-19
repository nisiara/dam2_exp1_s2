package com.help.app.presentation.screens.services

import HelpTopBar
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.help.app.data.repository.ServiceRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ServicesScreen(
    serviceId: String?,
    onBackClick: () -> Unit = {},
    onNavigateToBooking: (String) -> Unit = {}
) {
  val service = ServiceRepository.getServiceById(serviceId)

  Scaffold(
    topBar = { HelpTopBar(title = "Servicio", onBackClick = onBackClick) },
    bottomBar = {
      if (service != null) {
        Box(modifier = Modifier.padding(bottom = 32.dp)) {
          Button(
            onClick = { onNavigateToBooking(service.id) },
            modifier = Modifier
              .fillMaxWidth()
              .height(86.dp)
              .padding(16.dp)
          ) {
            Text("Elegir ${service.name}")
          }
        }
      }
    }
  ) { innerPadding ->
    if (service == null) {
      Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
        Text("Servicio no encontrado", modifier = Modifier.padding(16.dp))
      }
    } else {
      Column(
        modifier = Modifier
          .fillMaxSize()
          .padding(innerPadding)
          .verticalScroll(rememberScrollState())
      ) {
        Image(
          painter = painterResource(id = service.imageResId),
          contentDescription = null,
          modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.5f),
          contentScale = ContentScale.Crop
        )
        Column(modifier = Modifier.padding(16.dp)) {
          Text(
            text = service.name,
            style = MaterialTheme.typography.headlineSmall
          )
          Spacer(modifier = Modifier.height(4.dp))
          Text(
            text = service.formattedPrice,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Black
          )
          Spacer(modifier = Modifier.height(24.dp))
          Text(
            text = service.description,
            style = MaterialTheme.typography.bodyMedium
          )
        }
      }
    }
  }
}
