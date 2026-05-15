package com.ruthu.nammayantara.data.model

data class Booking(
    val id: String = "",
    val equipmentId: String = "",
    val equipmentName: String = "",
    val ownerId: String = "",
    val renterId: String = "",
    val renterPhone: String = "",
    val startDate: Long = 0L,
    val endDate: Long = 0L,
    val totalCost: Double = 0.0,
    val status: String = "Pending", // "Pending", "Accepted", "Declined"
    val createdAt: Long = System.currentTimeMillis()
)
