package com.example.jatrenammapride.data.models

import kotlinx.serialization.Serializable

@Serializable
data class Event(
    val id: String = "",
    val title: String = "",
    val titleKannada: String? = null,
    val titleHindi: String? = null,
    val description: String = "",
    val category: String = "OTHER",
    val startTime: Long = 0,
    val endTime: Long = 0,
    val venue: String = "",
    val venueLatLng: LatLngData? = null,
    val status: String = "UPCOMING",
    val imageUrl: String? = null,
    val organizerName: String? = null,
    val organizerContact: String? = null,
    val culturalStoryId: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

@Serializable
data class LatLngData(
    val latitude: Double = 0.0,
    val longitude: Double = 0.0
)

enum class EventCategory {
    RELIGIOUS, ENTERTAINMENT, SPORTS, COMMERCIAL, SAFETY, OTHER
}

enum class EventStatus {
    LIVE, UPCOMING, COMPLETED
}
