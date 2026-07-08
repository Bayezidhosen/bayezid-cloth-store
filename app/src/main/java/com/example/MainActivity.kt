package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.ui.Screen
import com.example.ui.StoreViewModel
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.CartScreen
import com.example.ui.screens.CategoriesScreen
import com.example.ui.screens.CheckoutScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.AdminPanelScreen
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MainAppShell
import com.example.ui.screens.ProductDetailScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    private val viewModel: StoreViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val currentScreen by viewModel.currentScreen.collectAsState()

                if (currentScreen == Screen.Splash) {
                    SplashScreen(viewModel)
                } else if (currentScreen == Screen.Auth) {
                    AuthScreen(viewModel)
                } else {
                    MainAppShell(viewModel) { innerPadding ->
                        when (val scr = currentScreen) {
                            is Screen.Home -> HomeScreen(viewModel, innerPadding)
                            is Screen.ProductDetail -> ProductDetailScreen(viewModel, scr.productId, innerPadding)
                            is Screen.Categories -> CategoriesScreen(viewModel, innerPadding)
                            is Screen.Search -> SearchScreen(viewModel, innerPadding)
                            is Screen.Cart -> CartScreen(viewModel, innerPadding)
                            is Screen.Checkout -> CheckoutScreen(viewModel, innerPadding)
                            is Screen.Dashboard -> DashboardScreen(viewModel, innerPadding)
                            is Screen.Admin -> AdminPanelScreen(viewModel, innerPadding)
                            is Screen.Chat -> ChatScreen(viewModel, innerPadding)
                            else -> {}
                        }
                    }
                }
            }
        }
    }
}

