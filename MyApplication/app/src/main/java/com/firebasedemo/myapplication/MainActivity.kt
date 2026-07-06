package com.firebasedemo.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.size
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.firebasedemo.myapplication.core.theme.LittleLemonColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.firebasedemo.myapplication.core.navigation.Gallery
import com.firebasedemo.myapplication.presentation.auth.LoginScreen
import com.firebasedemo.myapplication.presentation.home.HomeScreen
import com.firebasedemo.myapplication.core.navigation.Home
import com.firebasedemo.myapplication.core.navigation.Location
import com.firebasedemo.myapplication.core.navigation.Login
import com.firebasedemo.myapplication.core.navigation.Menu
import com.firebasedemo.myapplication.core.navigation.ProductDetail
import com.firebasedemo.myapplication.core.navigation.Signup
import com.firebasedemo.myapplication.core.navigation.TabDestination
import com.firebasedemo.myapplication.core.theme.MyApplicationTheme
import com.firebasedemo.myapplication.presentation.auth.SignupScreen
import com.firebasedemo.myapplication.presentation.gallery.ScrollableGalleryScreen
import com.firebasedemo.myapplication.core.utils.SessionManager // <-- Ensure this is imported!
import com.firebasedemo.myapplication.presentation.dishdetail.ProductDetailScreen
import com.firebasedemo.myapplication.presentation.menu.MenuScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val context = LocalContext.current
            val sessionManager = remember { SessionManager(context) }

            val tokenState by sessionManager.getToken.collectAsState(initial = "LOADING")

            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    if (tokenState == "LOADING") {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator()
                        }
                    } else {
                        val startDestination = if (tokenState.isNullOrEmpty()) Login.route else Home.route

                        MyNavigation(startDestination = startDestination)
                    }
                }
            }
        }
    }
}

@Composable
fun MyNavigation(startDestination: String) {
    val navController = rememberNavController()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val tabDestinations = listOf(Home, Menu, Location)
    val showBottomBar = tabDestinations.any { it.route == currentRoute }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                MyBottomNavigation(
                    navController = navController,
                    currentRoute = currentRoute,
                    tabs = tabDestinations
                )
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.padding(paddingValues),
            enterTransition = { slideInHorizontally(initialOffsetX = { fullWidth -> fullWidth }) },
            exitTransition = { slideOutHorizontally(targetOffsetX = { fullWidth -> -fullWidth }) },
            popEnterTransition = { slideInHorizontally(initialOffsetX = { fullWidth -> -fullWidth }) },
            popExitTransition = { slideOutHorizontally(targetOffsetX = { fullWidth -> fullWidth }) }
        ) {
            composable(Login.route) { LoginScreen(navController) }
            composable(Signup.route) { SignupScreen(navController) }
            composable(Gallery.route) { ScrollableGalleryScreen() }
            composable(Menu.route) { MenuScreen(navController) }
            composable(Home.route) { HomeScreen(navController) }
            composable(Location.route) { LocationScreen(navController) }
            composable(
                route = ProductDetail.route,
                arguments = listOf(navArgument("productId") { type = NavType.StringType })
            ) { backStackEntry ->
                val productId = backStackEntry.arguments?.getString("productId") ?: ""

                ProductDetailScreen(productId = productId, navController = navController)
            }
        }
    }
}

@Composable
fun MyBottomNavigation(
    navController: NavController,
    currentRoute: String?,
    tabs: List<TabDestination>
) {
    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 8.dp
    ) {
        tabs.forEach { destination ->
            val isSelected = currentRoute == destination.route

            NavigationBarItem(
                label = {
                    Text(
                        text = destination.title,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                    )
                },
                icon = {
                    Icon(
                        painter = painterResource(id = destination.icon),
                        contentDescription = destination.title,
                        modifier = Modifier.size(26.dp)
                    )
                },
                selected = isSelected,
                onClick = {
                    navController.navigate(destination.route) {
                        popUpTo(Home.route) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = LittleLemonColor.green,
                    selectedTextColor = LittleLemonColor.green,
                    indicatorColor = Color.White,

                    unselectedIconColor = LittleLemonColor.charcoal,
                    unselectedTextColor = LittleLemonColor.charcoal
                )
            )
        }
    }
}