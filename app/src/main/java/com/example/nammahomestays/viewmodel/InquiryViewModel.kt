package com.example.nammahomestays.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.nammahomestays.data.Inquiry
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class InquiryUiState(
    val inquiries: List<Inquiry> = listOf(

        Inquiry(
            id = "1",
            travelerName = "Priya Sharma",
            phoneNumber = "+91 98765 11111",
            message = "Hi! We are 2 friends planning to visit this weekend. Do you have availability for Friday and Saturday? We would love to try your bamboo shoot curry!",
            date = "Today, 9:30 AM",
            guests = 2,
            checkInDate = "This Friday",
            isRead = false
        ),

        Inquiry(
            id = "2",
            travelerName = "Rahul & Family",
            phoneNumber = "+91 87654 22222",
            message = "Namaste! We are a family of 4 with 2 kids. Is your place child-friendly? We are interested in the farm experience.",
            date = "Yesterday",
            guests = 4,
            checkInDate = "Next week",
            isRead = false
        ),

        Inquiry(
            id = "3",
            travelerName = "Ananya Desai",
            phoneNumber = "+91 76543 33333",
            message = "Hello Lakshmi Amma, I saw your listing on Namma-HomeStay. I am a solo traveler looking for an authentic village experience for 3 days. Can you share more details?",
            date = "2 days ago",
            guests = 1,
            checkInDate = "Flexible",
            isRead = true
        )
    )
)

class InquiryViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(InquiryUiState())

    val uiState: StateFlow<InquiryUiState> =
        _uiState.asStateFlow()

    fun markAsRead(inquiryId: String) {

        _uiState.update { state ->

            val updatedInquiries = state.inquiries.map { inquiry ->

                if (inquiry.id == inquiryId) {
                    inquiry.copy(isRead = true)
                } else {
                    inquiry
                }
            }

            state.copy(inquiries = updatedInquiries)
        }
    }

    fun deleteInquiry(inquiryId: String) {

        _uiState.update { state ->

            state.copy(
                inquiries = state.inquiries.filter {
                    it.id != inquiryId
                }
            )
        }
    }
}