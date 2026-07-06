package com.firebasedemo.myapplication.presentation.gallery

import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.firebasedemo.myapplication.presentation.components.GalleryCell
@Preview(showBackground = true)
@Composable
fun ScrollableGalleryScreen() {
    LazyVerticalGrid(columns = GridCells.Adaptive(140.dp)) {
        items (10){
            GalleryCell()
        }
    }
}
