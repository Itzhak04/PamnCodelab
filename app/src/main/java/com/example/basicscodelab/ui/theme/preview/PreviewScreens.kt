package com.example.basicscodelab.ui.theme.preview


import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.basicscodelab.ui.theme.MyApp
import com.example.basicscodelab.ui.theme.gretings.GreetingList
import com.example.basicscodelab.ui.theme.onboarding.OnboardingScreen
import com.example.basicscodelab.ui.theme.BasicsCodelabTheme
import com.example.basicscodelab.ui.theme.login.LoginScreen

@Preview(
    showBackground = true,
    widthDp = 320,
    heightDp = 320,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "OnboardingPreviewDark"
)
@Preview(showBackground = true, widthDp = 320, heightDp = 320)
@Composable
fun OnboardingPreview() {
    BasicsCodelabTheme {
        OnboardingScreen(onContinueClicked = {})
    }
}

@Preview(
    showBackground = true,
    widthDp = 320,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "GreetingPreviewDark"
)
@Preview(showBackground = true, widthDp = 320, name = "GreetingPreviewLight")
@Composable
fun GreetingPreview() {
    BasicsCodelabTheme {
        GreetingList()
    }
}

@Preview(showBackground = true)
@Composable
fun MyAppPreview() {
    BasicsCodelabTheme {
        MyApp(Modifier)
    }
}
@Preview(
    showBackground = true,
    widthDp = 360,
    heightDp = 640,
    name = "LoginScreenPreview"
)
@Composable
fun LoginScreenPreview() {
    BasicsCodelabTheme {
        LoginScreen()
    }
}