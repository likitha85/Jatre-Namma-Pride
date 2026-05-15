package com.example.jatrenammapride.data.models

import kotlinx.serialization.Serializable

@Serializable
data class Stall(
    val id: String = "",
    val name: String = "",
    val category: String = "FOOD",
    val subcategory: String? = null,
    val location: LatLngData? = null,
    val description: String = "",
    val ownerName: String? = null,
    val ownerContact: String? = null
)
