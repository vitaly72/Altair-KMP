package app.vitaliy.altair.feature.dashboard.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.vitaliy.altair.data.repository.LaunchesRepository
import app.vitaliy.altair.data.repository.NasaRepository
import app.vitaliy.altair.di.ViewModelKey
import app.vitaliy.altair.di.scope.AppScope
import app.vitaliy.altair.feature.dailyspacemedia.presentation.DailySpaceMediaUiState
import co.touchlab.kermit.Logger
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.binding
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@Inject
@ViewModelKey(DashboardViewModel::class)
@ContributesIntoMap(AppScope::class, binding = binding<ViewModel>())
class DashboardViewModel(
    private val nasaRepository: NasaRepository,
    private val launchesRepository: LaunchesRepository,
) : ViewModel() {

    val dailySpaceMediaState: StateFlow<DailySpaceMediaUiState>
        field = MutableStateFlow<DailySpaceMediaUiState>(DailySpaceMediaUiState.Loading)

    val launchesState: StateFlow<LaunchesUiState>
        field = MutableStateFlow<LaunchesUiState>(
            LaunchesUiState(
                isLoading = true,
                launches = emptyList(),
            )
        )

    init {
        viewModelScope.launch {
            try {
                val dailySpaceMedia = nasaRepository.getDailySpaceMedia()

                Logger.d(tag = "DashboardViewModel") {
                    "Fetched daily space media: $dailySpaceMedia"
                }

                dailySpaceMediaState.value = DailySpaceMediaUiState.Success(dailySpaceMedia)
            } catch (_: Exception) {
                dailySpaceMediaState.value = DailySpaceMediaUiState.Error("Failed to load")
                Logger.e(tag = "DashboardViewModel") {
                    "Failed to fetch daily space media"
                }
            }
        }

        viewModelScope.launch {
            try {
                val launches = launchesRepository.getUpcomingLaunches()
                launchesState.value = LaunchesUiState(
                    isLoading = false,
                    launches = launches
                )
            } catch (_: Exception) {
                Logger.e(tag = "DashboardViewModel") {
                    "Failed to fetch upcoming launches"
                }
            }
        }
    }
}