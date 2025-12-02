package com.example.lostfound

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.Crossfade
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lostfound.model.ui.AddPostScreen
import com.example.lostfound.model.ui.MainScreen


import com.example.lostfound.ui.SplashScreen
import com.example.lostfound.model.viewmodel.LostFoundViewModel


enum class AppScreen {
    SPLASH,
    HOME,
    ADD_POST
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel: LostFoundViewModel = viewModel()


            var currentScreen by remember { mutableStateOf(AppScreen.SPLASH) }


            Crossfade(targetState = currentScreen, label = "ScreenTransition") { screen ->
                when (screen) {
                    AppScreen.SPLASH -> {
                        SplashScreen(onAnimationFinished = {
                            currentScreen = AppScreen.HOME
                        })
                    }
                    AppScreen.HOME -> {
                        MainScreen(
                            viewModel = viewModel,
                            onAddClick = { currentScreen = AppScreen.ADD_POST }
                        )
                    }
                    AppScreen.ADD_POST -> {
                        AddPostScreen(
                            viewModel = viewModel,
                            onBack = { currentScreen = AppScreen.HOME }
                        )
                    }
                }
            }
        }
    }
}