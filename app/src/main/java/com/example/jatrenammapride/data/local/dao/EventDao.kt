package com.example.jatrenammapride.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.jatrenammapride.data.local.entities.CachedEvent
import kotlinx.coroutines.flow.Flow

@Dao
interface EventDao {
    @Query("SELECT * FROM cached_events ORDER BY start_time ASC")
    fun getAllEvents(): Flow<List<CachedEvent>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(events: List<CachedEvent>)

    @Query("DELETE FROM cached_events")
    suspend fun deleteAll()
}
