package com.littlelemon.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.*

val Green = Color(0xFF495E57)
val Yellow = Color(0xFFF4CE14)
class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  val prefs = getSharedPreferences("profile", MODE_PRIVATE)
  val db = MenuDatabase.open(applicationContext)
  setContent {
   MaterialTheme(colorScheme = lightColorScheme(primary = Green, secondary = Yellow, background = Color.White, surface = Color.White)) {
    val nav = rememberNavController()
    val start = remember { if (prefs.getString("email", "").isNullOrBlank()) "onboarding" else "home" }
    NavHost(navController = nav, startDestination = start) {
     composable("onboarding") { Onboarding { first,last,email ->
      prefs.edit().putString("first",first).putString("last",last).putString("email",email).apply()
      nav.navigate("home") { popUpTo("onboarding") { inclusive = true } }
     } }
     composable("home") { Home(db) { nav.navigate("profile") } }
     composable("profile") { Profile(prefs.getString("first", "").orEmpty(), prefs.getString("last", "").orEmpty(), prefs.getString("email", "").orEmpty(), { nav.popBackStack() }) {
      prefs.edit().clear().apply()
      nav.navigate("onboarding") { popUpTo("home") { inclusive = true }; launchSingleTop = true }
     } }
    }
   }
  }
 }
}
