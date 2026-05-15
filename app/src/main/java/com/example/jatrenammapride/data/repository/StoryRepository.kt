package com.example.jatrenammapride.data.repository

import com.example.jatrenammapride.data.local.dao.StoryDao
import com.example.jatrenammapride.data.local.entities.CachedStory
import com.example.jatrenammapride.data.models.Story
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID

class StoryRepository(private val storyDao: StoryDao) {
    fun getAllStories(): Flow<List<Story>> {
        return storyDao.getAllStories().map { cachedStories ->
            cachedStories.map { it.toStory() }
        }
    }

    suspend fun postStory(story: Story) {
        storyDao.insert(
            CachedStory(
                id = story.id.ifEmpty { UUID.randomUUID().toString() },
                title = story.title,
                content = story.content,
                imageUrl = story.imageUrl,
                category = story.category,
                readTime = story.readTime
            )
        )
    }

    private fun CachedStory.toStory() = Story(
        id = id,
        title = title,
        content = content,
        imageUrl = imageUrl,
        category = category,
        readTime = readTime,
        createdAt = cachedAt
    )
}
