package com.example.jatrenammapride

import android.app.Application
import androidx.room.Room
import com.example.jatrenammapride.data.local.JatreDatabase

import com.example.jatrenammapride.data.local.entities.CachedEvent
import com.example.jatrenammapride.data.local.entities.CachedStory
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.util.*

class JatreApplication : Application() {
    
    lateinit var database: JatreDatabase
    private val applicationScope = CoroutineScope(SupervisorJob())

    override fun onCreate() {
        super.onCreate()
        
        database = Room.databaseBuilder(
            applicationContext,
            JatreDatabase::class.java, "jatre-db"
        )
        .fallbackToDestructiveMigration()
        .build()

        prepopulateDatabase()
    }

    private fun prepopulateDatabase() {
        applicationScope.launch {
            val eventDao = database.eventDao()
            val events = eventDao.getAllEvents().first()
            if (events.isEmpty()) {
                val calendar = Calendar.getInstance()
                val today = calendar.timeInMillis
                
                // Set to 4 PM today
                calendar.set(Calendar.HOUR_OF_DAY, 16)
                calendar.set(Calendar.MINUTE, 0)
                val startTime1 = calendar.timeInMillis
                val endTime1 = startTime1 + (3 * 3600 * 1000) // 3 hours later

                // Set to 6 PM today
                calendar.set(Calendar.HOUR_OF_DAY, 18)
                val startTime2 = calendar.timeInMillis
                val endTime2 = startTime2 + (3 * 3600 * 1000)

                // Set to 8 PM today
                calendar.set(Calendar.HOUR_OF_DAY, 20)
                val startTime3 = calendar.timeInMillis
                val endTime3 = startTime3 + (3 * 3600 * 1000)

                eventDao.insertAll(listOf(
                    CachedEvent(
                        id = "1",
                        title = "Rathotsava Procession",
                        titleKannada = "ರಥೋತ್ಸವ ಮೆರವಣಿಗೆ",
                        description = "Grand chariot procession of the village deity.",
                        category = "RELIGIOUS",
                        startTime = startTime1,
                        endTime = endTime1,
                        venue = "Main Temple to Central Square",
                        latitude = 12.9716,
                        longitude = 77.5946,
                        imageUrl = null
                    ),
                    CachedEvent(
                        id = "2",
                        title = "Wrestling Match",
                        titleKannada = "ಕುಸ್ತಿ ಪಂದ್ಯ",
                        description = "Traditional village wrestling competition.",
                        category = "SPORTS",
                        startTime = startTime2,
                        endTime = endTime2,
                        venue = "Sports Ground",
                        latitude = 12.9720,
                        longitude = 77.5950,
                        imageUrl = null
                    ),
                    CachedEvent(
                        id = "3",
                        title = "Drama Performance",
                        titleKannada = "ಯಕ್ಷಗಾನ",
                        description = "Traditional Yakshagana performance.",
                        category = "ENTERTAINMENT",
                        startTime = startTime3,
                        endTime = endTime3,
                        venue = "Open Air Theatre",
                        latitude = 12.9725,
                        longitude = 77.5955,
                        imageUrl = null
                    )
                ))

                // Prepopulate Stories
                database.storyDao().insertAll(listOf(
                    CachedStory(
                        id = "s1",
                        title = "Origin of the Jatre",
                        content = "The legend says this fair started 300 years ago...",
                        category = "ORIGINS",
                        readTime = 5,
                        imageUrl = null
                    ),
                    CachedStory(
                        id = "s2",
                        title = "Sacred Traditions",
                        content = "Learn about the rituals performed during the fair...",
                        category = "RELIGIOUS",
                        readTime = 3,
                        imageUrl = null
                    )
                ))
            }
        }
    }
}
