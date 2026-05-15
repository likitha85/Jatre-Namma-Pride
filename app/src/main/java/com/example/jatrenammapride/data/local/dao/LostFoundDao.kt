package com.example.jatrenammapride.data.local.dao

import androidx.room.*
import com.example.jatrenammapride.data.local.entities.CachedLostFound
import kotlinx.coroutines.flow.Flow

@Dao
interface LostFoundDao {
    @Query("SELECT * FROM lost_found WHERE status = 'ACTIVE' ORDER BY postedAt DESC")
    fun getActiveReports(): Flow<List<CachedLostFound>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReport(report: CachedLostFound)

    @Query("UPDATE lost_found SET status = 'RESOLVED' WHERE id = :reportId")
    suspend fun markAsResolved(reportId: Int)
}
