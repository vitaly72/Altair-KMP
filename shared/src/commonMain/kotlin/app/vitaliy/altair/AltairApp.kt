package app.vitaliy.altair

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
import app.vitaliy.altair.core.designsystem.component.AltairBackground
import app.vitaliy.altair.di.RootGraph
import app.vitaliy.altair.feature.dailyspacemedia.presentation.DailySpaceMediaNavKey
import app.vitaliy.altair.feature.dailyspacemedia.presentation.DailySpaceMediaScreen
import app.vitaliy.altair.feature.dashboard.presentation.DashboardNavKey
import app.vitaliy.altair.feature.dashboard.presentation.DashboardScreen
import dev.zacsweers.metrox.viewmodel.LocalMetroViewModelFactory
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

private val navigationConfig = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(DashboardNavKey::class, DashboardNavKey.serializer())
            subclass(DailySpaceMediaNavKey::class, DailySpaceMediaNavKey.serializer())
        }
    }
}

@Composable
fun AltairApp(
    rootGraph: RootGraph,
    modifier: Modifier = Modifier,
) {
    CompositionLocalProvider(LocalMetroViewModelFactory provides rootGraph.metroViewModelFactory) {
        AltairBackground(modifier = modifier) {
            AltairApp()
        }
    }
}

@Composable
@OptIn(
    ExperimentalMaterial3Api::class,
    ExperimentalComposeUiApi::class,
)
private fun AltairApp(modifier: Modifier = Modifier) {
    Scaffold(
        modifier = modifier,
        containerColor = Color.Transparent,
        contentColor = MaterialTheme.colorScheme.onBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .consumeWindowInsets(padding)
                .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal)),
        ) {
            val backStack = rememberNavBackStack(navigationConfig, DashboardNavKey)

            NavDisplay(
                backStack = backStack,
                onBack = {
                    if (backStack.size > 1) {
                        backStack.removeLastOrNull()
                    }
                },
                entryProvider = entryProvider {
                    entry<DashboardNavKey> {
                        DashboardScreen {
                            backStack.add(DailySpaceMediaNavKey)
                        }
                    }
                    entry<DailySpaceMediaNavKey> { _ ->
                        DailySpaceMediaScreen {
                            backStack.removeLastOrNull()
                        }
                    }
                }
            )
        }
    }
}