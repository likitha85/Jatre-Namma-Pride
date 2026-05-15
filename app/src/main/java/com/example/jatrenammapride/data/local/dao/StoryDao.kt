package com.example.jatrenammapride.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.jatrenammapride.data.local.entities.CachedStory
import kotlinx.coroutines.flow.Flow

@Dao
interface StoryDao {
    @Query("SELECT * FROM cached_stories")
    fun getAllStories(): Flow<List<CachedStory>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(stories: List<CachedStory>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(story: CachedStory)

    @Query("DELETE FROM cached_stories")
    suspend fun deleteAll()
}
