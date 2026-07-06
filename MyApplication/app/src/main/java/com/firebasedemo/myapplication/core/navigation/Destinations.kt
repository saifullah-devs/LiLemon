package com.firebasedemo.myapplication.core.navigation

import com.firebasedemo.myapplication.R

interface Destination {
    val route: String
}

interface TabDestination : Destination {
    val icon: Int
    val title: String
}

object Login : Destination {
    override val route = "Login"
}

object Signup : Destination {
    override val route = "Signup"
}

object ProductDetail : Destination {
    override val route = "ProductDetail/{productId}"

    fun createRoute(productId: String): String {
        return "ProductDetail/$productId"
    }
}


object Gallery : Destination {
    override val route = "Gallery"
}

object Home : TabDestination {
    override val route = "Home"
    override val icon = R.drawable.ic_home
    override val title = "Home"
}

object Menu : TabDestination {
    override val route = "Menu"
    override val icon = R.drawable.ic_menu
    override val title = "Menu"
}

object Location : TabDestination {
    override val route = "Location"
    override val icon = R.drawable.ic_location
    override val title = "Location"
}