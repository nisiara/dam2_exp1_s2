package com.help.app.presentation.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp


@Composable
fun UserWelcome(modifier: Modifier = Modifier){
  Row( modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.spacedBy(12.dp),
    verticalAlignment = Alignment.CenterVertically

  ) {
    Box(
      modifier = Modifier
        .size(50.dp)
        .clip(CircleShape)
        .background(MaterialTheme.colorScheme.secondary)
    ) {
      Text(
        text = "HM",
        color = Color.White,
        modifier = Modifier.align(Alignment.Center)
      )
    }
    Column() {
      Text(text = "Buenos dias ☀\uFE0F", style = MaterialTheme.typography.titleSmall, color = Color.Gray, fontWeight = FontWeight.Light)
      Text(text = "Bienvenido a Handyman" , style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

    }

  }
}