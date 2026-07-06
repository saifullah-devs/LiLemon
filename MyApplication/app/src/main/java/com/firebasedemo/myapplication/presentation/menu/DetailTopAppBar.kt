package com.firebasedemo.myapplication.presentation.menu

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.firebasedemo.myapplication.R
import com.firebasedemo.myapplication.core.navigation.Gallery
import com.firebasedemo.myapplication.core.theme.LittleLemonColor

@Composable
fun DetailTopAppBar(navController: NavController) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        IconButton(onClick = { navController.popBackStack() }) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back Icon",
                modifier = Modifier.size(24.dp),
                tint = LittleLemonColor.charcoal
            )
        }

        Image(
            painter = painterResource(R.drawable.littlelemonimgtxt_nobg),
            contentDescription = "App Logo",
            modifier = Modifier.fillMaxWidth(0.5F).padding(horizontal = 20.dp)
        )

        IconButton(onClick = { navController.navigate(Gallery.route) }) {
            Image(
                painter = painterResource(R.drawable.ic_basket),
                contentDescription = "Basket",
                modifier = Modifier.size(24.dp)
            )
        }
    }
}