package com.example.uberclone.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.uberclone.ui.screens.activity.TripsScreen
import com.example.uberclone.ui.screens.bookings.BookingScreen
import com.example.uberclone.ui.screens.home.HomeScreen
import com.example.uberclone.ui.screens.profile.ProfileScreen
import com.example.uberclone.viewmodel.RideViewModel

sealed class Screen(val route: String, val label: String) {
    object Home : Screen("home", "Home")
    object Trips : Screen("trips", "Trips")
    object Profile : Screen("profile", "Profile")
    object Booking : Screen("booking", "Booking")
}

@Composable
fun AppNavGraph(rideViewModel: RideViewModel) {
    val navController = rememberNavController()
    val bottomItems = listOf(Screen.Home, Screen.Trips, Screen.Profile)

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                bottomItems.forEach { screen ->
                    val icon = when (screen) {
                        Screen.Home -> Icons.Default.Home
                        Screen.Trips -> Icons.Default.List
                        Screen.Profile -> Icons.Default.Person
                        Screen.Booking -> Icons.Default.Home
                    }

                    NavigationBarItem(
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(imageVector = icon, contentDescription = screen.label) },
                        label = { Text(screen.label) }
                    )
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    paddingValues = paddingValues,
                    rideViewModel = rideViewModel,
                    onBookNow = { navController.navigate(Screen.Booking.route) }
                )
            }

            composable(Screen.Booking.route) {
                BookingScreen(
                    paddingValues = paddingValues,
                    rideViewModel = rideViewModel,
                    onBackHome = {
                        navController.popBackStack(Screen.Home.route, false)
                    }
                )
            }

            composable(Screen.Trips.route) {
                TripsScreen(
                    paddingValues = paddingValues,
                    rideViewModel = rideViewModel
                )
            }

            composable(Screen.Profile.route) {
                ProfileScreen(
                    paddingValues = paddingValues
                )
            }
        }
    }
}