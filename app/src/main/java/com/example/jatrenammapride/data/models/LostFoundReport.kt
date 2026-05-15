package com.example.jatrenammapride.data.models

import kotlinx.serialization.Serializable

@Serializable
data class LostFoundReport(
    val id: String = "",
    val type: String = "LOST_ITEM", // LOST_PERSON, LOST_ITEM, FOUND_ITEM
    val title: String = "",
    val description: String = "",
    val photoUrl: String? = null,
    val location: String = "",
    val locationLatLng: LatLngData? = null,
    val contactNumber: String = "",
    val postedBy: String = "",
    val postedAt: Long = System.currentTimeMillis(),
    val status: String = "ACTIVE", // ACTIVE, RESOLVED
    val resolvedAt: Long? = null,
    val resolvedBy: String? = null
)

enum class ReportType {
    LOST_PERSON, LOST_ITEM, FOUND_ITEM
}
