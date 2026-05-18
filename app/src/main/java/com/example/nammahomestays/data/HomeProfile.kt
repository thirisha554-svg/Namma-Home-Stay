package com.example.nammahomestays.data

import kotlinx.serialization.Serializable

@Serializable
data class HomeProfile(
    val homeName: String = "",
    val hostName: String = "",
    val phoneNumber: String = "",
    val dailyRate: Int = 0,
    val description: String = "",
    val roomPhotos: List<String> = emptyList(),
    val toiletPhotos: List<String> = emptyList(),
    val farmPhotos: List<String> = emptyList(),
    val verificationChecks: List<VerificationCheck> = defaultVerificationChecks()
)

@Serializable
data class VerificationCheck(
    val id: String,
    val label: String,
    val isCompleted: Boolean = false
)

fun defaultVerificationChecks(): List<VerificationCheck> = listOf(
    VerificationCheck("clean_room", "Clean Room & Fresh Bedding"),
    VerificationCheck("clean_toilet", "Clean Toilet with Running Water"),
    VerificationCheck("mosquito_net", "Mosquito Nets Provided"),
    VerificationCheck("first_aid", "First Aid Kit Available"),
    VerificationCheck("safe_drinking", "Safe Drinking Water"),
    VerificationCheck("power_backup", "Power Backup Available"),
    VerificationCheck("local_food", "Fresh Local Food Prepared"),
    VerificationCheck("emergency_contact", "Emergency Contact Shared")
)
