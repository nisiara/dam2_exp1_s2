import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@ExperimentalMaterial3Api
@Composable
fun HelpTopBar(
  title: String,
  onBackClick: (() -> Unit)? = null,
  onHistoryClick: (() -> Unit)? = null,
  containerColor: Color = MaterialTheme.colorScheme.primaryContainer
) {
  TopAppBar(
    title = { Text(title) },
    navigationIcon = {
      if (onBackClick != null) {
        IconButton(onClick = onBackClick) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Volver"
          )
        }
      }
    },
    actions = {
      if (onHistoryClick != null) {
        IconButton(onClick = onHistoryClick) {
          Icon(
            imageVector = Icons.Default.History,
            contentDescription = "Historial"
          )
        }
      }
    },
    colors = TopAppBarDefaults.topAppBarColors(
      containerColor = containerColor,
      titleContentColor = if (containerColor == Color.Transparent) Color.White else MaterialTheme.colorScheme.primary,
      navigationIconContentColor = if (containerColor == Color.Transparent) Color.White else MaterialTheme.colorScheme.primary,
      actionIconContentColor = if (containerColor == Color.Transparent) Color.White else MaterialTheme.colorScheme.primary,
    )
  )
}
