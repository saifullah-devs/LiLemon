package com.firebasedemo.myapplication.presentation.dishdetail

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.firebasedemo.myapplication.core.theme.LittleLemonColor
import com.firebasedemo.myapplication.presentation.menu.DetailTopAppBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
    productId: String,
    navController: NavController,
    viewModel: ProductDetailViewModel = viewModel()
) {
    LaunchedEffect(productId) {
        viewModel.fetchProductDetails(productId)
    }

    val uiState by viewModel.uiState.collectAsState()

    var selectedAddonIds by remember { mutableStateOf(setOf<String>()) }

    Scaffold(
        topBar = {
            DetailTopAppBar(navController = navController)
        },
        bottomBar = {
            if (uiState is DetailUiState.Success) {
                val product = (uiState as DetailUiState.Success).product

                val addonsTotal = product.addons
                    ?.filter { selectedAddonIds.contains(it.id) }
                    ?.sumOf { it.price } ?: 0.0
                val totalPrice = product.price + addonsTotal

                Surface(
                    color = Color.White,
                    shadowElevation = 8.dp
                ) {
                    Button(
                        onClick = { /* TODO: Add to Cart logic */ },
                        colors = ButtonDefaults.buttonColors(containerColor = LittleLemonColor.yellow),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .height(50.dp)
                    ) {
                        Text(
                            text = "Add for $${"%.2f".format(totalPrice)}",
                            color = LittleLemonColor.charcoal,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        },
        containerColor = Color.White
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            when (uiState) {
                is DetailUiState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = LittleLemonColor.yellow
                    )
                }
                is DetailUiState.Error -> {
                    Text(
                        text = (uiState as DetailUiState.Error).message,
                        color = Color.Red,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                is DetailUiState.Success -> {
                    val product = (uiState as DetailUiState.Success).product

                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        item {
                            AsyncImage(
                                model = product.fullImageUrl,
                                contentDescription = product.name,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxWidth().height(280.dp)
                            )
                        }

                        item {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = product.name,
                                    style = MaterialTheme.typography.headlineMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = LittleLemonColor.charcoal
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = product.description,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color.Gray,
                                    lineHeight = 22.sp
                                )

                                Spacer(modifier = Modifier.height(24.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        painter = painterResource(android.R.drawable.ic_dialog_map),
                                        contentDescription = "Delivery",
                                        tint = Color.Gray,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Delivery time: ", color = Color.Gray, fontSize = 14.sp)
                                    Text(
                                        text = "${product.delivery_time ?: 20} minutes",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        color = LittleLemonColor.charcoal
                                    )

                                    Spacer(modifier = Modifier.weight(1f))

                                    Surface(
                                        shape = RoundedCornerShape(16.dp),
                                        color = Color(0xFFF0F0F0),
                                        modifier = Modifier.clickable { /* Handle change location */ }
                                    ) {
                                        Text(
                                            text = "Change",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                            color = LittleLemonColor.charcoal
                                        )
                                    }
                                }
                            }
                        }

                        if (!product.addons.isNullOrEmpty()) {
                            item {
                                Text(
                                    text = "Add",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                                    color = LittleLemonColor.charcoal
                                )
                            }

                            items(product.addons) { addon ->
                                val isChecked = selectedAddonIds.contains(addon.id)

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            selectedAddonIds = if (isChecked) {
                                                selectedAddonIds - addon.id
                                            } else {
                                                selectedAddonIds + addon.id
                                            }
                                        }
                                        .padding(horizontal = 16.dp, vertical = 4.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = addon.name,
                                        fontSize = 16.sp,
                                        color = LittleLemonColor.charcoal
                                    )

                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = "$${"%.2f".format(addon.price)}",
                                            fontSize = 16.sp,
                                            color = LittleLemonColor.charcoal
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Checkbox(
                                            checked = isChecked,
                                            onCheckedChange = { checked ->
                                                selectedAddonIds = if (checked) {
                                                    selectedAddonIds + addon.id
                                                } else {
                                                    selectedAddonIds - addon.id
                                                }
                                            },
                                            colors = CheckboxDefaults.colors(
                                                checkedColor = LittleLemonColor.green,
                                                uncheckedColor = Color.LightGray,
                                                checkmarkColor = Color.White
                                            )
                                        )
                                    }
                                }
                            }

                            item {
                                Spacer(modifier = Modifier.height(80.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}