package com.example.jatrenammapride.data.models

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val uid: String = "",
    val name: String = "",
    val phone: String = "",
    val photoUrl: String? = null,
    val language: String = "en",
    val createdAt: Long = System.currentTimeMillis(),
    val fcmToken: String? = null,
    val isGuest: Boolean = false
)
