package com.example.jatrenammapride.data.repository

import com.example.jatrenammapride.data.local.dao.EventDao
import com.example.jatrenammapride.data.local.entities.CachedEvent
import com.example.jatrenammapride.data.models.Event
import com.example.jatrenammapride.data.models.LatLngData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class EventRepository(
    private val eventDao: EventDao
) {
    fun getAllEvents(): Flow<List<Event>> {
        return eventDao.getAllEvents().map { cachedList ->
            cachedList.map { it.toEvent() }
        }
    }

    private fun CachedEvent.toEvent() = Event(
        id = id,
        title = title,
        titleKannada = titleKannada,
        description = description,
        category = category,
        startTime = startTime,
        endTime = endTime,
        venue = venue,
        venueLatLng = LatLngData(latitude ?: 0.0, longitude ?: 0.0),
        imageUrl = imageUrl
    )
}
