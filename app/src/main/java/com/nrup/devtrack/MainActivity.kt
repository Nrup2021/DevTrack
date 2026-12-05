package com.nrup.devtrack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.nrup.devtrack.core.designsystem.theme.DevTrackTheme
import com.nrup.devtrack.feature.main.AppScaffold
import dagger.hilt.android.AndroidEntryPoint

/**
 * Main Activity entry point for DevTrack application.
 *
 * Architecture Notes:
 * - Annotated with [@AndroidEntryPoint] to allow Hilt dependency injection into Activity scope.
 * - Single Activity Architecture using Jetpack Compose with edge-to-edge window insets enabled.
 * - Integrated Android 12+ [installSplashScreen] API for smooth theme-aware native splash loading.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DevTrackTheme {
                AppScaffold()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppScaffoldPreview() {
    DevTrackTheme {
        AppScaffold()
    }
}
