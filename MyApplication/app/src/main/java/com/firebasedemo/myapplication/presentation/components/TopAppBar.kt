package com.firebasedemo.myapplication.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.DrawerState
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.firebasedemo.myapplication.R
import com.firebasedemo.myapplication.core.navigation.Gallery
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun TopAppBar(drawerState: DrawerState, scope: CoroutineScope, navController: NavHostController){
    Row (horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth()){
        IconButton(onClick = {scope.launch { drawerState.open() }}) {
            Image(
                painter = painterResource(R.drawable.ic_hamburger_menu),
                contentDescription = "Menu Icon",
                modifier = Modifier.size(24.dp)
            )
        }
        Image(
            painter = painterResource(R.drawable.littlelemonimgtxt_nobg),
            contentDescription = "App Logo",
            modifier = Modifier.fillMaxWidth(0.5F).padding(horizontal = 20.dp)
        )
        IconButton(onClick = {navController.navigate(Gallery.route)}) {
            Image(
                painter = painterResource(R.drawable.ic_basket),
                contentDescription = "Gallery",
                modifier = Modifier.size(24.dp)
            )
        }
    }
}
