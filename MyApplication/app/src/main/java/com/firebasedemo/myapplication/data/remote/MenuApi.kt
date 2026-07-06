package com.firebasedemo.myapplication.data.remote


import com.firebasedemo.myapplication.domain.models.CategoriesResponse
import com.firebasedemo.myapplication.domain.models.DishDetailResponse
import com.firebasedemo.myapplication.domain.models.MenuResponse
import com.firebasedemo.myapplication.domain.models.Product
import com.firebasedemo.myapplication.domain.models.WeeklySpecialsResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface MenuApiService {

    @GET("api/menu/categories")
    suspend fun getCategories(): Response<CategoriesResponse>

    @GET("api/menu/weekly-specials")
    suspend fun getWeeklySpecials(): Response<WeeklySpecialsResponse>

    @GET("api/menu")
    suspend fun getMenu(): Response<MenuResponse>

    @GET("api/menu/{id}")
    suspend fun getDishDetails(@Path("id") id: String): Response<DishDetailResponse>
}