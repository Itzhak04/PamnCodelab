package com.example.basicscodelab.ui.theme

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.basicscodelab.ui.theme.gretings.GreetingList
import com.example.basicscodelab.ui.theme.login.LoginScreen
import com.example.basicscodelab.ui.theme.onboarding.OnboardingScreen

@Composable
fun MyApp(modifier: Modifier = Modifier) {
    var showOnboarding by rememberSaveable { mutableStateOf(true) }

    Surface(modifier = modifier.fillMaxSize()) {
        if (showOnboarding) {
            OnboardingScreen(onContinueClicked = { showOnboarding = false })
        } else {
            LoginScreen()
        }
    }
}
