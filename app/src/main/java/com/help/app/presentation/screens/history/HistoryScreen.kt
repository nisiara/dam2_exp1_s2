package com.help.app.presentation.screens.history

import HelpTopBar
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.help.app.presentation.composables.convertMillisToDate
import com.help.app.data.local.database.HelpDatabase
import com.help.app.data.local.entities.BookingEntity
import com.help.app.data.repository.BookingRepository

@ExperimentalMaterial3Api
@Composable
fun HistoryScreen(
  onBackClick: () -> Unit = {}
) {
  val context = LocalContext.current
  val database = HelpDatabase.getDatabase(context)
  val repository = BookingRepository(database.bookingDao())
  val viewModel: HistoryViewModel = viewModel(factory = HistoryViewModelFactory(repository))

  val scheduledBookings by viewModel.scheduledBookings.collectAsState(initial = emptyList())
  val completedBookings by viewModel.completedBookings.collectAsState(initial = emptyList())

  var selectedTabIndex by remember { mutableIntStateOf(0) }
  val tabs = listOf("Agendados", "Realizados")

  Scaffold(
    topBar = { HelpTopBar(title = "Historial", onBackClick = onBackClick) }
  ) { innerPadding ->
    Column(modifier = Modifier.padding(innerPadding)) {
      TabRow(selectedTabIndex = selectedTabIndex) {
        tabs.forEachIndexed { index, title ->
          Tab(
            selected = selectedTabIndex == index,
            onClick = { selectedTabIndex = index },
            text = { Text(title) }
          )
        }
      }

      when (selectedTabIndex) {
        0 -> BookingList(scheduledBookings) { booking ->
          viewModel.markAsCompleted(booking)
        }
        1 -> BookingList(completedBookings, showCheckbox = false) {}
      }
    }
  }
}

@Composable
fun BookingList(
  bookings: List<BookingEntity>,
  showCheckbox: Boolean = true,
  onStatusChange: (BookingEntity) -> Unit
) {
  if (bookings.isEmpty()) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
      Text("No hay servicios en esta categoría", color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
  } else {
    LazyColumn(
      modifier = Modifier.fillMaxSize().padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      items(bookings) { booking ->
        BookingCard(booking, showCheckbox, onStatusChange)
      }
    }
  }
}

@Composable
fun BookingCard(
  booking: BookingEntity,
  showCheckbox: Boolean,
  onStatusChange: (BookingEntity) -> Unit
) {
  Card(
    modifier = Modifier.fillMaxWidth(),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
  ) {
    Row(
      modifier = Modifier.padding(16.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Column(modifier = Modifier.weight(1f)) {
        Text(text = booking.serviceName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Text(text = "${convertMillisToDate(booking.dateMillis)} - ${String.format("%02d:%02d", booking.hour, booking.minute)}", style = MaterialTheme.typography.bodyMedium)
        Text(text = "Total: $${booking.totalPrice.toInt()}", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
      }

      if (showCheckbox) {
        Checkbox(
          checked = booking.isCompleted,
          onCheckedChange = { onStatusChange(booking) }
        )
      }
    }
  }
}
