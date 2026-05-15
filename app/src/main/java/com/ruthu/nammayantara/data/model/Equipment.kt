package com.ruthu.nammayantara.data.model

data class Equipment(
    val id: String = "",
    val ownerId: String = "",
    val name: String = "",
    val category: String = "",
    val pricePerDay: Double = 0.0,
    val description: String = "",
    val location: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val imageUrl: String = "",
    val isAvailable: Boolean = true,
    val rating: Float = 0f
)
