package com.example.jatrenammapride

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.jatrenammapride.data.repository.EventRepository
import com.example.jatrenammapride.data.repository.LostFoundRepository
import com.example.jatrenammapride.data.repository.StoryRepository
import com.example.jatrenammapride.ui.auth.LoginScreen
import com.example.jatrenammapride.ui.events.EventScheduleScreen
import com.example.jatrenammapride.ui.events.EventViewModel
import com.example.jatrenammapride.ui.home.HomeScreen
import com.example.jatrenammapride.ui.lostfound.LostFoundBoardScreen
import com.example.jatrenammapride.ui.lostfound.LostFoundViewModel
import com.example.jatrenammapride.ui.stories.CultureStoriesScreen
import com.example.jatrenammapride.ui.stories.StoryViewModel
import com.example.jatrenammapride.ui.theme.JatreNammaPrideTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        val app = application as JatreApplication
        val eventRepository = EventRepository(app.database.eventDao())
        val lostFoundRepository = LostFoundRepository(app.database.lostFoundDao())
        val storyRepository = StoryRepository(app.database.storyDao())

        setContent {
            JatreNammaPrideTheme {
                JatreApp(eventRepository, lostFoundRepository, storyRepository)
            }
        }
    }
}

@Composable
fun JatreApp(
    eventRepository: EventRepository,
    lostFoundRepository: LostFoundRepository,
    storyRepository: StoryRepository
) {
    val navController = rememberNavController()
    
    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onLoginSuccess = { navController.navigate("home") { popUpTo("login") { inclusive = true } } },
                onContinueAsGuest = { navController.navigate("home") { popUpTo("login") { inclusive = true } } }
            )
        }
        composable("home") {
            HomeScreen(
                onNavigateToEvents = { navController.navigate("events") },
                onNavigateToLostFound = { navController.navigate("lost_found") },
                onNavigateToSafety = { navController.navigate("safety") },
                onNavigateToStories = { navController.navigate("stories") }
            )
        }
        composable("events") {
            val viewModel: EventViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return EventViewModel(eventRepository) as T
                    }
                }
            )
            EventScheduleScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
                onEventClick = { /* TODO */ }
            )
        }
        composable("lost_found") {
            val viewModel: LostFoundViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return LostFoundViewModel(lostFoundRepository) as T
                    }
                }
            )
            LostFoundBoardScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToPost = { /* TODO */ }
            )
        }
        composable("safety") {
            com.example.jatrenammapride.ui.safety.SafetyHubScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable("stories") {
            val viewModel: StoryViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return StoryViewModel(storyRepository) as T
                    }
                }
            )
            CultureStoriesScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
