package com.example.nammahomestays.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class DashboardUiState(
    val unreadInquiries: Int = 2,
    val todayMenuItems: Int = 4,
    val verificationProgress: Float = 0.75f,
    val localSpotsCount: Int = 5,
    val hostName: String = "Lakshmi Amma"
)

class DashboardViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()
}
