package com.example.nammahomestays.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.nammahomestays.data.HomeProfile
import com.example.nammahomestays.data.defaultVerificationChecks
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class HomeProfileUiState(
    val profile: HomeProfile = HomeProfile(
        homeName = "Lakshmi's Namma Mane",
        hostName = "Lakshmi Amma",
        phoneNumber = "+91 98765 43210",
        dailyRate = 800,
        description = "Traditional coastal home with organic farm. Enjoy authentic Karnataka cuisine and peaceful village life.",
        roomPhotos = emptyList(),
        toiletPhotos = emptyList(),
        farmPhotos = emptyList(),
        verificationChecks = defaultVerificationChecks().mapIndexed { index, check ->
            check.copy(isCompleted = index < 6)
        }
    ),
    val isEditing: Boolean = false,
    val showAddPhotoDialog: Boolean = false,
    val activePhotoCategory: PhotoCategory = PhotoCategory.ROOM
)

enum class PhotoCategory {
    ROOM, TOILET, FARM
}

class HomeProfileViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(HomeProfileUiState())
    val uiState: StateFlow<HomeProfileUiState> = _uiState.asStateFlow()

    fun toggleVerificationCheck(checkId: String) {
        _uiState.update { state ->
            val updatedChecks = state.profile.verificationChecks.map { check ->
                if (check.id == checkId) check.copy(isCompleted = !check.isCompleted) else check
            }
            state.copy(profile = state.profile.copy(verificationChecks = updatedChecks))
        }
    }

    fun updateHomeName(name: String) {
        _uiState.update { it.copy(profile = it.profile.copy(homeName = name)) }
    }

    fun updateHostName(name: String) {
        _uiState.update { it.copy(profile = it.profile.copy(hostName = name)) }
    }

    fun updateDailyRate(rate: String) {
        val rateInt = rate.toIntOrNull() ?: 0
        _uiState.update { it.copy(profile = it.profile.copy(dailyRate = rateInt)) }
    }

    fun updateDescription(desc: String) {
        _uiState.update { it.copy(profile = it.profile.copy(description = desc)) }
    }

    fun toggleEditing() {
        _uiState.update { it.copy(isEditing = !it.isEditing) }
    }

    fun showAddPhoto(category: PhotoCategory) {
        _uiState.update { it.copy(showAddPhotoDialog = true, activePhotoCategory = category) }
    }

    fun dismissAddPhoto() {
        _uiState.update { it.copy(showAddPhotoDialog = false) }
    }
}
