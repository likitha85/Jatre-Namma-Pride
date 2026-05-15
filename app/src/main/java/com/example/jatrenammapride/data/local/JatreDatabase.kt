package com.example.jatrenammapride.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.jatrenammapride.data.local.dao.EventDao
import com.example.jatrenammapride.data.local.dao.StoryDao
import com.example.jatrenammapride.data.local.dao.LostFoundDao
import com.example.jatrenammapride.data.local.entities.CachedEvent
import com.example.jatrenammapride.data.local.entities.CachedStory
import com.example.jatrenammapride.data.local.entities.CachedLostFound
import com.example.jatrenammapride.data.local.entities.UserPreferences

@Database(
    entities = [CachedEvent::class, CachedStory::class, UserPreferences::class, CachedLostFound::class],
    version = 2,
    exportSchema = false
)
abstract class JatreDatabase : RoomDatabase() {
    abstract fun eventDao(): EventDao
    abstract fun storyDao(): StoryDao
    abstract fun lostFoundDao(): LostFoundDao
}
