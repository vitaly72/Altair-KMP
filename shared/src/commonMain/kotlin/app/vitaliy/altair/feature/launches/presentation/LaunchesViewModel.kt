package app.vitaliy.altair.feature.launches.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.vitaliy.altair.data.repository.LaunchesRepository
import app.vitaliy.altair.di.ViewModelKey
import app.vitaliy.altair.di.scope.AppScope
import app.vitaliy.altair.feature.dashboard.presentation.LaunchesUiState
import co.touchlab.kermit.Logger
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.binding
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@Inject
@ViewModelKey(LaunchesViewModel::class)
@ContributesIntoMap(AppScope::class, binding = binding<ViewModel>())
class LaunchesViewModel(
    private val launchesRepository: LaunchesRepository,
) : ViewModel() {

    val launchesState: StateFlow<LaunchesUiState>
        field = MutableStateFlow(LaunchesUiState(isLoading = true, launches = emptyList()))

    init {
        viewModelScope.launch {
            try {
                launchesState.value = LaunchesUiState(
                    isLoading = false,
                    launches = launchesRepository.getUpcomingLaunches(),
                )
            } catch (_: Exception) {
                launchesState.value = LaunchesUiState(isLoading = false, launches = emptyList())
                Logger.e(tag = "LaunchesViewModel") {
                    "Failed to fetch upcoming launches"
                }
            }
        }
    }
}
