package com.firebasedemo.myapplication.presentation.auth

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.firebasedemo.myapplication.core.navigation.Login

@Composable
fun LogoutButton(
    navController: NavController,
    viewModel: AuthViewModel = viewModel()
) {
    val context = LocalContext.current

    Button(
        onClick = {
            viewModel.logout(context)

            navController.navigate(Login.route) {
                popUpTo(0) { inclusive = true }
                launchSingleTop = true
            }
        }
    ) {
        Text("Log Out")
    }
}