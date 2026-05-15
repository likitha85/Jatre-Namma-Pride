package com.example.jatrenammapride.data.local.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_preferences")
data class UserPreferences(
    @PrimaryKey
    val id: Int = 1,
    
    @ColumnInfo(name = "language")
    val language: String = "en",
    
    @ColumnInfo(name = "notifications_enabled")
    val notificationsEnabled: Boolean = true,
    
    @ColumnInfo(name = "offline_mode")
    val offlineMode: Boolean = false,
    
    @ColumnInfo(name = "last_sync")
    val lastSync: Long = 0
)
