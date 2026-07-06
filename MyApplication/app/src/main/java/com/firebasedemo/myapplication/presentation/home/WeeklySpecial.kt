package com.firebasedemo.myapplication.presentation.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.firebasedemo.myapplication.R
import com.firebasedemo.myapplication.core.navigation.ProductDetail
import com.firebasedemo.myapplication.presentation.components.MenuDish
import com.firebasedemo.myapplication.domain.models.WeeklySpecial
import com.firebasedemo.myapplication.domain.models.Product

@Composable
fun WeeklySpecial(specials: List<WeeklySpecial>,
                  navController: NavHostController,) {
    Column {
        Text(
            text = stringResource(R.string.weeklySpecial),
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(8.dp)
        )

        specials.forEach { special ->
            val productToDisplay = Product(
                id = special.id,
                name = special.name,
                description = special.description,
                price = special.price,
                category_id = null,
                image_url = special.image_url,
                delivery_time = null,
                is_addon_only = false,
                category = null
            )

            MenuDish(product = productToDisplay, onDishClick = { productId ->
                navController.navigate(ProductDetail.createRoute(productId))
        })
        }
    }
}