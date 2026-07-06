package com.firebasedemo.myapplication.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material3.DrawerState
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
@Composable
fun DrawPanel(drawerState: DrawerState, scope: CoroutineScope) {
    ModalDrawerSheet {
        Column(modifier = Modifier.padding(16.dp)) {

            repeat(10) {
                Text(
                    text = "Item $it",
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
                )
            }

            IconButton(onClick = {
                scope.launch { drawerState.close() }
            }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                    contentDescription = "Exit Drawer"
                )
            }
        }
    }
}
