package com.example.jatrenammapride.ui.lostfound

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jatrenammapride.data.models.LostFoundReport
import com.example.jatrenammapride.data.repository.LostFoundRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LostFoundViewModel(private val repository: LostFoundRepository) : ViewModel() {

    private val _reports = MutableStateFlow<List<LostFoundReport>>(emptyList())
    val reports: StateFlow<List<LostFoundReport>> = _reports.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getActiveReports().collect {
                _reports.value = it
            }
        }
    }

    fun markAsResolved(reportId: String) {
        viewModelScope.launch {
            repository.markAsResolved(reportId)
        }
    }

    fun postReport(report: LostFoundReport) {
        viewModelScope.launch {
            repository.postReport(report)
        }
    }
}
