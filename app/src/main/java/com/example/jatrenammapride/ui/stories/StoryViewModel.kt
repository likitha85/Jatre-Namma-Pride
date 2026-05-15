package com.example.jatrenammapride.ui.stories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jatrenammapride.data.models.Story
import com.example.jatrenammapride.data.repository.StoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class StoryViewModel(private val repository: StoryRepository) : ViewModel() {

    private val _stories = MutableStateFlow<List<Story>>(emptyList())
    val stories: StateFlow<List<Story>> = _stories.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getAllStories().collect {
                _stories.value = it
            }
        }
    }

    fun postStory(story: Story) {
        viewModelScope.launch {
            repository.postStory(story)
        }
    }
}
