package com.example.nammahomestays.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.nammahomestays.data.LocalSpot
import com.example.nammahomestays.data.SpotType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

data class LocalGuideUiState(
    val spots: List<LocalSpot> = listOf(
        LocalSpot(
            id = "1",
            name = "Hidden Jog Falls Trail",
            description = "A secret path behind the main viewpoint that locals use. Best visited during monsoon season for the full mist experience.",
            distance = "3 km",
            type = SpotType.WATERFALL,
            isSecret = true
        ),
        LocalSpot(
            id = "2",
            name = "Sunset Point (Kodachadri)",
            description = "Unmarked viewpoint with 360-degree views of the Western Ghats. Pack chai and snacks for the best experience.",
            distance = "8 km",
            type = SpotType.VIEWPOINT,
            isSecret = true
        ),
        LocalSpot(
            id = "3",
            name = "Ancient Marikamba Temple",
            description = "500-year-old temple with unique Dravidian architecture. The temple pond has medicinal properties according to locals.",
            distance = "2 km",
            type = SpotType.TEMPLE,
            isSecret = false
        ),
        LocalSpot(
            id = "4",
            name = "Moodabidri Spice Farm",
            description = "Family-run organic spice farm offering guided walks. Learn about cardamom, pepper, and vanilla cultivation.",
            distance = "5 km",
            type = SpotType.FARM,
            isSecret = false
        ),
        LocalSpot(
            id = "5",
            name = "Secret Beach Cove",
            description = "Accessible only through a narrow path between coconut groves. Pristine and rarely visited by tourists.",
            distance = "12 km",
            type = SpotType.BEACH,
            isSecret = true
        )
    ),
    val showAddDialog: Boolean = false,
    val newSpotName: String = "",
    val newSpotDescription: String = "",
    val newSpotDistance: String = "",
    val selectedSpotType: SpotType = SpotType.VIEWPOINT
)

class LocalGuideViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(LocalGuideUiState())
    val uiState: StateFlow<LocalGuideUiState> = _uiState.asStateFlow()

    fun deleteSpot(spotId: String) {
        _uiState.update { state ->
            state.copy(spots = state.spots.filter { it.id != spotId })
        }
    }

    fun addSpot() {
        _uiState.update { state ->
            val newSpot = LocalSpot(
                id = UUID.randomUUID().toString(),
                name = state.newSpotName,
                description = state.newSpotDescription,
                distance = state.newSpotDistance,
                type = state.selectedSpotType,
                isSecret = true
            )
            state.copy(
                spots = state.spots + newSpot,
                newSpotName = "",
                newSpotDescription = "",
                newSpotDistance = "",
                showAddDialog = false
            )
        }
    }

    fun updateNewSpotName(name: String) {
        _uiState.update { it.copy(newSpotName = name) }
    }

    fun updateNewSpotDescription(desc: String) {
        _uiState.update { it.copy(newSpotDescription = desc) }
    }

    fun updateNewSpotDistance(distance: String) {
        _uiState.update { it.copy(newSpotDistance = distance) }
    }

    fun updateSelectedSpotType(type: SpotType) {
        _uiState.update { it.copy(selectedSpotType = type) }
    }

    fun showAddDialog() {
        _uiState.update { it.copy(showAddDialog = true) }
    }

    fun dismissAddDialog() {
        _uiState.update { it.copy(showAddDialog = false) }
    }
}
