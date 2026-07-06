package com.firebasedemo.myapplication.presentation.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.firebasedemo.myapplication.core.theme.LittleLemonColor

@Composable
fun MenuCategory(
    category: String,
    isSelected: Boolean = false,
    onClick: () -> Unit = {}
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) LittleLemonColor.charcoal else Color.LightGray,
            contentColor = if (isSelected) Color.White else LittleLemonColor.charcoal
        ),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.padding(end = 8.dp)
    ) {
        Text(
            text = category,
            fontWeight = FontWeight.Bold
        )
    }
}