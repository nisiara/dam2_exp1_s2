package com.help.app.data.repository

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BugReport
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.CleaningServices
import androidx.compose.material.icons.outlined.ImagesearchRoller
import androidx.compose.material.icons.outlined.Plumbing
import androidx.compose.material.icons.outlined.Yard
import com.help.app.R
import com.help.app.data.model.Service

object ServiceRepository {
  val services = listOf(
    Service(
      id = "limpieza",
      name = "Limpieza",
      description = "Limpieza general para el hogar u oficina. Personal calificado y confiable.",
      basePrice = 6000.0,
      icon = Icons.Outlined.CleaningServices,
      imageResId = R.drawable.servicio_limpieza
    ),
    Service(
      id = "plagas",
      name = "Control Plagas",
      description = "Desinfección y control de plagas profesional. Garantizamos resultados.",
      basePrice = 45000.0,
      icon = Icons.Outlined.BugReport,
      imageResId = R.drawable.servicio_plagas
    ),
    Service(
      id = "gasfiteria",
      name = "Gasfiteria",
      description = "Reparación de cañerías, filtraciones e instalaciones sanitarias.",
      basePrice = 15000.0,
      icon = Icons.Outlined.Plumbing,
      imageResId = R.drawable.servicio_gasfiteria
    ),
    Service(
      id = "jardineria",
      name = "Jardineria",
      description = "Cuidado de áreas verdes, poda y mantenimiento de jardines.",
      basePrice = 8000.0,
      icon = Icons.Outlined.Yard,
      imageResId = R.drawable.servicio_jardineria
    ),
    Service(
      id = "reparacion",
      name = "Reparación",
      description = "Arreglos generales del hogar: muebles, puertas, ventanas y más.",
      basePrice = 12000.0,
      icon = Icons.Outlined.Build,
      imageResId = R.drawable.servicio_reparacion
    ),
    Service(
      id = "pintura",
      name = "Pintura",
      description = "Pintura de interiores y exteriores con acabados de alta calidad.",
      basePrice = 20000.0,
      icon = Icons.Outlined.ImagesearchRoller,
      imageResId = R.drawable.servicio_pintura
    )
  )

  fun getServiceById(id: String?): Service? {
    return services.find { it.id == id }
  }
}
