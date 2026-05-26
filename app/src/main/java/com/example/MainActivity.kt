package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ui.screens.AdminScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.GameScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.OnlineMultiplayerScreen
import com.example.ui.screens.ShopScreen
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()

                    NavHost(navController = navController, startDestination = "home") {
                        composable("home") {
                            HomeScreen(
                                onPlayClick = { navController.navigate("game") },
                                onAdminClick = { navController.navigate("admin") },
                                onAuthClick = { navController.navigate("auth") },
                                onShopClick = { navController.navigate("shop") },
                                onOnlineClick = { navController.navigate("online") }
                            )
                        }
                        composable("game") {
                            GameScreen(
                                onBack = { navController.popBackStack() }
                            )
                        }
                        composable("admin") {
                            AdminScreen(
                                onBack = { navController.popBackStack() }
                            )
                        }
                        composable("auth") {
                            AuthScreen(
                                onBack = { navController.popBackStack() }
                            )
                        }
                        composable("shop") {
                            ShopScreen(
                                onBack = { navController.popBackStack() },
                                onEarnCoins = { /* Update user state */ }
                            )
                        }
                        composable("online") {
                            OnlineMultiplayerScreen(
                                onBack = { navController.popBackStack() },
                                onJoinRoom = { roomId -> navController.navigate("game") }
                            )
                        }
                    }
                }
            }
        }
    }
}

