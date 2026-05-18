package com.example.nammahomestays.data

import kotlinx.serialization.Serializable

@Serializable
data class LocalSpot(
    val id: String,
    val name: String,
    val description: String,
    val distance: String,
    val type: SpotType,
    val imageUrl: String? = null,
    val isSecret: Boolean = true
)

enum class SpotType {
    WATERFALL, VIEWPOINT, TEMPLE, BEACH, TREK, FARM, OTHER
}
