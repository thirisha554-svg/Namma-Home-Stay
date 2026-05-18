package com.example.nammahomestays.data

import kotlinx.serialization.Serializable

@Serializable
data class MenuItem(
    val id: String,
    val name: String,
    val description: String = "",
    val category: MenuCategory = MenuCategory.DINNER,
    val price: Int = 0,
    val isAvailable: Boolean = true
)

enum class MenuCategory {
    BREAKFAST, LUNCH, DINNER, SNACK, BEVERAGE
}
