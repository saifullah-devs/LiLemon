package com.firebasedemo.myapplication.domain.models

data class CategoriesResponse(val categories: List<Category>)
data class MenuResponse(val menu: List<Product>)
data class WeeklySpecialsResponse(val weekly_specials: List<WeeklySpecial>)
data class DishDetailResponse(val dish: Product)

data class Category(
    val id: String,
    val name: String,
    val description: String?
)

data class Product(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val category_id: String?,
    val image_url: String?,
    val delivery_time: Int?,
    val is_addon_only: Boolean,
    val category: CategoryName?,
    val addons: List<Product>? = null
) {
    val fullImageUrl: String
        get() = if (image_url != null) {
            "https://iqmtzhygauknlfrxbwps.supabase.co/storage/v1/object/public/dishes-gallery/$image_url"
        } else {
            ""
        }
}

data class CategoryName(val name: String)

data class WeeklySpecial(
    val special_id: String,
    val promotional_text: String?,
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val image_url: String?
) {
    val fullImageUrl: String
        get() = if (image_url != null) {
            "https://iqmtzhygauknlfrxbwps.supabase.co/storage/v1/object/public/dishes-gallery/$image_url"
        } else {
            ""
        }
}