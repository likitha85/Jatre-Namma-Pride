package com.example.jatrenammapride.data.models

import kotlinx.serialization.Serializable

@Serializable
data class Story(
    val id: String = "",
    val title: String = "",
    val titleKannada: String? = null,
    val titleHindi: String? = null,
    val description: String = "",
    val content: String = "",
    val contentKannada: String? = null,
    val contentHindi: String? = null,
    val imageUrl: String? = null,
    val audioUrl: String? = null,
    val category: String = "CULTURE",
    val readTime: Int = 0,
    val language: List<String> = listOf("en"),
    val createdAt: Long = System.currentTimeMillis()
)
