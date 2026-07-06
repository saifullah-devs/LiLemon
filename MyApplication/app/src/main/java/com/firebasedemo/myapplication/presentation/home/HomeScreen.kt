package com.firebasedemo.myapplication.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.firebasedemo.myapplication.R
import com.firebasedemo.myapplication.core.navigation.ProductDetail
import com.firebasedemo.myapplication.core.theme.LittleLemonColor
import com.firebasedemo.myapplication.presentation.components.DrawPanel
import com.firebasedemo.myapplication.presentation.components.MenuCategory
import com.firebasedemo.myapplication.presentation.components.MenuDish
import com.firebasedemo.myapplication.presentation.components.TopAppBar

@Composable
fun HomeScreen(
    navController: NavHostController,
    viewModel: HomeViewModel = viewModel()
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val uiState by viewModel.uiState.collectAsState()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            DrawPanel(drawerState = drawerState, scope = scope)
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(drawerState = drawerState, scope = scope, navController)
            }
        ) { paddingValues ->

            when (uiState) {
                is HomeUiState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize().padding(paddingValues), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Color(0xFFF4CE14))
                    }
                }
                is HomeUiState.Error -> {
                    val errorMessage = (uiState as HomeUiState.Error).message

                    Column(
                        modifier = Modifier.fillMaxSize().padding(paddingValues),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = errorMessage,
                            color = Color.Red,
                            modifier = Modifier.padding(16.dp)
                        )

                        Button(
                            onClick = { viewModel.fetchHomeData() },
                            colors = ButtonDefaults.buttonColors(containerColor = LittleLemonColor.yellow)
                        ) {
                            Text("Retry", color = LittleLemonColor.charcoal)
                        }
                    }
                }
                is HomeUiState.Success -> {
                    val data = uiState as HomeUiState.Success

                    LazyColumn(modifier = Modifier.padding(paddingValues)) {
                        item {
                            UpperPanel()
                        }

                        item {
                            WeeklySpecial(specials = data.weeklySpecials, navController=navController)
                        }

                        item {
                            Text(
                                text = stringResource(R.string.Gallery),
                                fontSize = 26.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(8.dp)
                            )
                            LazyRow {
                                items(data.categories) { category ->
                                    MenuCategory(category = category.name)
                                }
                            }
                        }

                        item {
                            HorizontalDivider(
                                modifier = Modifier.padding(8.dp),
                                thickness = 1.dp,
                                color = Color.LightGray
                            )
                        }

                        items(data.menu) { product ->
                            MenuDish(product = product, onDishClick = { productId ->
                                navController.navigate(ProductDetail.createRoute(productId))
                            })
                        }
                    }
                }
            }
        }
    }
}