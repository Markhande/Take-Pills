package com.hemant.pillalert.domain

enum class DoseStatus {
    PENDING,
    TAKEN,
    MISSED
}

data class Medicine(
    val id: Long = 0,
    val name: String,
    val dose: String,
    val hour: Int,
    val minute: Int,
    val language: String = "en",
    val voiceEnabled: Boolean = true,
    val photoPath: String? = null,
    val status: DoseStatus = DoseStatus.PENDING,
)
