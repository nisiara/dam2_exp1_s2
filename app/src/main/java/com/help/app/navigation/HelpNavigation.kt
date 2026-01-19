package com.help.app.navigation

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.help.app.presentation.screens.booking.BookingScreen
import com.help.app.presentation.screens.history.HistoryScreen
import com.help.app.presentation.screens.home.HomeScreen
import com.help.app.presentation.screens.services.ServicesScreen
import com.help.app.presentation.screens.splash.SplashScreen
import com.help.app.presentation.screens.summary.SummaryScreen

sealed class Screen(val route: String) {
  object Splash : Screen("splash")
  object Home : Screen("home")
  object History : Screen("history")
  object ServiceDetail : Screen("service_detail/{serviceId}") {
    fun createRoute(serviceId: String) = "service_detail/$serviceId"
  }
  object Booking : Screen("booking/{serviceId}") {
    fun createRoute(serviceId: String) = "booking/$serviceId"
  }
  object Summary : Screen("summary/{serviceId}/{dateMillis}/{hour}/{minute}") {
    fun createRoute(serviceId: String, dateMillis: Long, hour: Int, minute: Int) =
      "summary/$serviceId/$dateMillis/$hour/$minute"
  }
}

@ExperimentalMaterial3Api
@Composable
fun HelpNavigation() {
  val navController = rememberNavController()

  NavHost(navController = navController, startDestination = Screen.Splash.route) {
    composable(Screen.Splash.route) {
      SplashScreen(onTimeOut = {
        navController.navigate(Screen.Home.route) {
          popUpTo(Screen.Splash.route) { inclusive = true }
        }
      })
    }
    composable(Screen.Home.route) {
      HomeScreen(
        onServiceClick = { serviceId ->
          navController.navigate(Screen.ServiceDetail.createRoute(serviceId))
        },
        onHistoryClick = {
          navController.navigate(Screen.History.route)
        }
      )
    }
    composable(Screen.History.route) {
        HistoryScreen(onBackClick = { navController.popBackStack() })
    }
    composable(
      route = Screen.ServiceDetail.route,
      arguments = listOf(navArgument("serviceId") { type = NavType.StringType })
    ) { backStackEntry ->
      val serviceId = backStackEntry.arguments?.getString("serviceId")
      ServicesScreen(
        serviceId = serviceId,
        onBackClick = { navController.popBackStack() },
        onNavigateToBooking = { id ->
          navController.navigate(Screen.Booking.createRoute(id))
        }
      )
    }
    composable(
      route = Screen.Booking.route,
      arguments = listOf(navArgument("serviceId") { type = NavType.StringType })
    ) { backStackEntry ->
      val serviceId = backStackEntry.arguments?.getString("serviceId")
      BookingScreen(
        serviceId = serviceId,
        onBackClick = { navController.popBackStack() },
        onConfirmBooking = { id, date, hour, min ->
          navController.navigate(Screen.Summary.createRoute(id, date, hour, min))
        }
      )
    }
    composable(
      route = Screen.Summary.route,
      arguments = listOf(
        navArgument("serviceId") { type = NavType.StringType },
        navArgument("dateMillis") { type = NavType.LongType },
        navArgument("hour") { type = NavType.IntType },
        navArgument("minute") { type = NavType.IntType }
      )
    ) { backStackEntry ->
      val serviceId = backStackEntry.arguments?.getString("serviceId")
      val dateMillis = backStackEntry.arguments?.getLong("dateMillis") ?: 0L
      val hour = backStackEntry.arguments?.getInt("hour") ?: 0
      val minute = backStackEntry.arguments?.getInt("minute") ?: 0

      SummaryScreen(
        serviceId = serviceId,
        dateMillis = dateMillis,
        hour = hour,
        minute = minute,
        onBackClick = { navController.popBackStack() },
        onFinish = {
          navController.navigate(Screen.Home.route) {
            popUpTo(Screen.Home.route) { inclusive = true }
          }
        }
      )
    }
  }
}
