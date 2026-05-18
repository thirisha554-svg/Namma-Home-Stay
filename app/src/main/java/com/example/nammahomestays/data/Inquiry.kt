package com.example.nammahomestays.data

import kotlinx.serialization.Serializable

@Serializable
data class Inquiry(
    val id: String,
    val travelerName: String,
    val phoneNumber: String,
    val message: String,
    val date: String,
    val guests: Int = 1,
    val checkInDate: String = "",
    val isRead: Boolean = false
)
