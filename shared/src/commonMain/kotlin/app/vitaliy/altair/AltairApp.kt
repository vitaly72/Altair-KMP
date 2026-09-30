package app.vitaliy.altair

import altair.shared.generated.resources.Res
import altair.shared.generated.resources.ic_home_24
import altair.shared.generated.resources.ic_image_24
import altair.shared.generated.resources.ic_rocket_24
import altair.shared.generated.resources.nav_home
import altair.shared.generated.resources.nav_launches
import altair.shared.generated.resources.nav_media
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
import app.vitaliy.altair.core.designsystem.component.AltairBottomBar
import app.vitaliy.altair.core.designsystem.component.BottomBarItem
import app.vitaliy.altair.di.RootGraph
import app.vitaliy.altair.feature.dailyspacemedia.presentation.DailySpaceMediaNavKey
import app.vitaliy.altair.feature.dailyspacemedia.presentation.DailySpaceMediaScreen
import app.vitaliy.altair.feature.dashboard.presentation.DashboardNavKey
import app.vitaliy.altair.feature.dashboard.presentation.DashboardScreen
import app.vitaliy.altair.feature.launches.presentation.LaunchesNavKey
import app.vitaliy.altair.feature.launches.presentation.LaunchesScreen
import dev.zacsweers.metrox.viewmodel.LocalMetroViewModelFactory
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

private val bottomBarItems = listOf<BottomBarItem<NavKey>>(
    BottomBarItem(DashboardNavKey, Res.drawable.ic_home_24, Res.string.nav_home),
    BottomBarItem(DailySpaceMediaNavKey, Res.drawable.ic_image_24, Res.string.nav_media),
    BottomBarItem(LaunchesNavKey, Res.drawable.ic_rocket_24, Res.string.nav_launches),
)

private val navigationConfig = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(DashboardNavKey::class, DashboardNavKey.serializer())
            subclass(DailySpaceMediaNavKey::class, DailySpaceMediaNavKey.serializer())
            subclass(LaunchesNavKey::class, LaunchesNavKey.serializer())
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
    val backStack = rememberNavBackStack(navigationConfig, DashboardNavKey)
    val currentKey = backStack.lastOrNull() ?: DashboardNavKey

    // Top-level destinations replace each other; Home stays at the root of the back stack.
    val navigateTo: (NavKey) -> Unit = { key ->
        if (key != currentKey) {
            while (backStack.size > 1) backStack.removeLastOrNull()
            if (key != DashboardNavKey) backStack.add(key)
        }
    }

    Scaffold(
        modifier = modifier,
        containerColor = Color.Transparent,
        contentColor = MaterialTheme.colorScheme.onBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            AltairBottomBar(
                items = bottomBarItems,
                selected = currentKey,
                onSelect = navigateTo,
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .consumeWindowInsets(padding)
                .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal)),
        ) {
            NavDisplay(
                backStack = backStack,
                onBack = {
                    if (backStack.size > 1) {
                        backStack.removeLastOrNull()
                    }
                },
                entryProvider = entryProvider {
                    entry<DashboardNavKey> {
                        DashboardScreen(
                            onClickDailySpaceMedia = { navigateTo(DailySpaceMediaNavKey) },
                            onClickLaunches = { navigateTo(LaunchesNavKey) },
                        )
                    }
                    entry<DailySpaceMediaNavKey> { DailySpaceMediaScreen() }
                    entry<LaunchesNavKey> { LaunchesScreen() }
                }
            )
        }
    }
}