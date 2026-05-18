package com.example.nammahomestays.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.nammahomestays.data.MenuCategory
import com.example.nammahomestays.data.MenuItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID



data class DailyMenuUiState(
    val menuItems: List<MenuItem> = listOf(
        MenuItem(UUID.randomUUID().toString(), "Akki Rotti", "Crispy rice flour flatbread with masala", MenuCategory.BREAKFAST, 40, true),
        MenuItem(UUID.randomUUID().toString(), "Bamboo Shoot Curry", "Fresh bamboo shoot in coconut gravy", MenuCategory.LUNCH, 60, true),
        MenuItem(UUID.randomUUID().toString(), "Neer Dosa", "Soft water rice pancakes", MenuCategory.DINNER, 35, true),
        MenuItem(UUID.randomUUID().toString(), "Pumpkin Halwa", "Sweet pumpkin dessert", MenuCategory.SNACK, 30, true),
        MenuItem(UUID.randomUUID().toString(), "Fresh Tender Coconut", "Straight from our trees", MenuCategory.BEVERAGE, 25, true),
    ),
    val newItemName: String = "",
    val newItemDescription: String = "",
    val newItemPrice: String = "",
    val selectedCategory: MenuCategory = MenuCategory.DINNER,
    val showAddDialog: Boolean = false
)

class DailyMenuViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(DailyMenuUiState())
    val uiState: StateFlow<DailyMenuUiState> = _uiState.asStateFlow()

    fun toggleAvailability(itemId: String) {
        _uiState.update { state ->
            val updatedItems = state.menuItems.map { item ->
                if (item.id == itemId) item.copy(isAvailable = !item.isAvailable) else item
            }
            state.copy(menuItems = updatedItems)
        }
    }

    fun deleteItem(itemId: String) {
        _uiState.update { state ->
            state.copy(menuItems = state.menuItems.filter { it.id != itemId })
        }
    }

    fun addItem() {
        _uiState.update { state ->
            val price = state.newItemPrice.toIntOrNull() ?: 0
            val newItem = MenuItem(
                id = UUID.randomUUID().toString(),
                name = state.newItemName,
                description = state.newItemDescription,
                category = state.selectedCategory,
                price = price,
                isAvailable = true
            )
            state.copy(
                menuItems = state.menuItems + newItem,
                newItemName = "",
                newItemDescription = "",
                newItemPrice = "",
                showAddDialog = false
            )
        }
    }

    fun updateNewItemName(name: String) {
        _uiState.update { it.copy(newItemName = name) }
    }

    fun updateNewItemDescription(desc: String) {
        _uiState.update { it.copy(newItemDescription = desc) }
    }

    fun updateNewItemPrice(price: String) {
        _uiState.update { it.copy(newItemPrice = price) }
    }

    fun updateSelectedCategory(category: MenuCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun showAddDialog() {
        _uiState.update { it.copy(showAddDialog = true) }
    }

    fun dismissAddDialog() {
        _uiState.update { it.copy(showAddDialog = false) }
    }
}
