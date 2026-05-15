package com.example.jatrenammapride.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lost_found")
data class CachedLostFound(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val type: String,
    val description: String,
    val location: String,
    val contactNumber: String,
    val postedAt: Long = System.currentTimeMillis(),
    val status: String = "ACTIVE"
)
