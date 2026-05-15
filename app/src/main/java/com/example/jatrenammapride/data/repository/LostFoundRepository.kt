package com.example.jatrenammapride.data.repository

import com.example.jatrenammapride.data.local.dao.LostFoundDao
import com.example.jatrenammapride.data.local.entities.CachedLostFound
import com.example.jatrenammapride.data.models.LostFoundReport
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class LostFoundRepository(
    private val lostFoundDao: LostFoundDao
) {
    fun getActiveReports(): Flow<List<LostFoundReport>> {
        return lostFoundDao.getActiveReports().map { cachedList ->
            cachedList.map { it.toReport() }
        }
    }

    suspend fun postReport(report: LostFoundReport) {
        lostFoundDao.insertReport(
            CachedLostFound(
                type = report.type,
                description = report.description,
                location = report.location,
                contactNumber = report.contactNumber
            )
        )
    }

    suspend fun markAsResolved(reportId: String) {
        lostFoundDao.markAsResolved(reportId.toInt())
    }

    private fun CachedLostFound.toReport() = LostFoundReport(
        id = id.toString(),
        type = type,
        description = description,
        location = location,
        contactNumber = contactNumber,
        postedAt = postedAt,
        status = status
    )
}
