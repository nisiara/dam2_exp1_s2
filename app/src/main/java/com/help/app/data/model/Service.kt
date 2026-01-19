package com.help.app.data.model

import androidx.compose.ui.graphics.vector.ImageVector

data class Service(
    val id: String,
    val name: String,
    val description: String,
    val basePrice: Double, // Cambiado a Double para cálculos
    val icon: ImageVector,
    val imageResId: Int
) {
    val formattedPrice: String get() = "$${basePrice.toInt()}"
}
