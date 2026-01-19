package com.help.app.presentation.screens.home

import HelpTopBar
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.help.app.presentation.composables.CardService
import com.help.app.presentation.composables.UserWelcome
import com.help.app.data.repository.ServiceRepository

@ExperimentalMaterial3Api
@Composable
fun HomeScreen(
    onServiceClick: (String) -> Unit = {},
    onHistoryClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
  Scaffold(
    topBar = { HelpTopBar(title = "Home", onHistoryClick = onHistoryClick) },
    modifier = modifier.fillMaxSize()
  ) { innerPadding ->
    Column(
      modifier = Modifier
        .padding(innerPadding)
        .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      UserWelcome()
      FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        maxItemsInEachRow = 2
      ) {
        ServiceRepository.services.forEach { service ->
          CardService(
            icon = service.icon,
            service = service.name,
            description = service.description,
            modifier = Modifier.weight(1f),
            onClick = { onServiceClick(service.id) }
          )
        }
      }
    }
  }
}
