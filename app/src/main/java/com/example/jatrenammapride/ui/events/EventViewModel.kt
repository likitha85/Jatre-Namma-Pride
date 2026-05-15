package com.example.jatrenammapride.ui.events

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jatrenammapride.data.models.Event
import com.example.jatrenammapride.data.repository.EventRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class EventViewModel(private val repository: EventRepository) : ViewModel() {

    private val _events = MutableStateFlow<List<Event>>(emptyList())
    val events: StateFlow<List<Event>> = _events.asStateFlow()

    val liveEvents = events.map { list ->
        val now = System.currentTimeMillis()
        list.filter { now in it.startTime..it.endTime }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val upcomingEvents = events.map { list ->
        val now = System.currentTimeMillis()
        list.filter { it.startTime > now }.sortedBy { it.startTime }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val completedEvents = events.map { list ->
        val now = System.currentTimeMillis()
        list.filter { it.endTime < now }.sortedByDescending { it.endTime }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            repository.getAllEvents().collect {
                _events.value = it
            }
        }
    }
}
