package com.pruebas.examenunidad3.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.pruebas.examenunidad3.ui.screens.details.DetailsScreen
import com.pruebas.examenunidad3.ui.screens.favorites.FavoritesScreen
import com.pruebas.examenunidad3.ui.screens.home.HomeScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    // Estructura básica con barra de navegación inferior (Bottom Bar)
    // Esto cumple con la diferenciación visual y de navegación respecto a tu compañero.
    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                // Botón Home
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                    label = { Text("Inicio") },
                    selected = currentDestination?.hierarchy?.any { it.route == "home" } == true,
                    onClick = {
                        navController.navigate("home") {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )

                // Botón Favoritos
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Favorite, contentDescription = "Favoritos") },
                    label = { Text("Favoritos") },
                    selected = currentDestination?.hierarchy?.any { it.route == "favorites" } == true,
                    onClick = {
                        navController.navigate("favorites") {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        // Contenedor de navegación (NavHost)
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {

            // 1. Pantalla Principal (Home)
            composable("home") {
                HomeScreen(
                    onNavigateToDetail = { pokemonId ->
                        navController.navigate("details/$pokemonId")
                    }
                )
            }

            // 2. Pantalla de Favoritos
            composable("favorites") {
                FavoritesScreen(
                    onNavigateToDetail = { pokemonId ->
                        navController.navigate("details/$pokemonId")
                    }
                )
            }

            // 3. Pantalla de Detalles (Conectada Completamente)
            composable(
                route = "details/{pokemonId}",
                arguments = listOf(navArgument("pokemonId") { type = NavType.IntType })
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getInt("pokemonId") ?: 0

                DetailsScreen(
                    pokemonId = id,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}