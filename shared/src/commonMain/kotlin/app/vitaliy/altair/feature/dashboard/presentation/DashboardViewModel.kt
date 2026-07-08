package app.vitaliy.altair.feature.dashboard.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.vitaliy.altair.data.repository.LaunchesRepository
import app.vitaliy.altair.data.repository.NasaRepository
import app.vitaliy.altair.di.ViewModelKey
import app.vitaliy.altair.di.scope.AppScope
import app.vitaliy.altair.domain.model.DailySpaceMedia
import app.vitaliy.altair.domain.model.SpaceMediaType
import co.touchlab.kermit.Logger
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.binding
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate

@Inject
@ViewModelKey(DashboardViewModel::class)
@ContributesIntoMap(AppScope::class, binding = binding<ViewModel>())
class DashboardViewModel(
    private val nasaRepository: NasaRepository,
    private val launchesRepository: LaunchesRepository,
) : ViewModel() {

    val dailySpaceMediaState: StateFlow<DailySpaceMediaUiState>
        field = MutableStateFlow<DailySpaceMediaUiState>(
            DailySpaceMediaUiState(
                isLoading = true,
                dailySpaceMedia = null,
            )
        )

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

                dailySpaceMediaState.value = DailySpaceMediaUiState(
                    isLoading = false,
                    dailySpaceMedia = dailySpaceMedia
                )
            } catch (_: Exception) {
                dailySpaceMediaState.value = DailySpaceMediaUiState(
                    isLoading = false,
                    dailySpaceMedia = mockDailySpaceMedia
                )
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

    private val mockDailySpaceMedia = DailySpaceMedia(
        title = "Saturn's Iapetus: Painted Moon",
        date = LocalDate.parse("2026-07-05"),
        explanation = "What has happened to Saturn's moon Iapetus?  Vast sections of this strange world are dark as coal, while others are as bright as snow.  To help better understand this unusually tinted moon, in 2007 NASA directed the robotic Cassini spacecraft then orbiting Saturn to swoop within 2,000 kilometers.  Pictured here, from about 75,000 kilometers out, is the hemisphere of Iapetus that is always trailing.  A large impact crater seen in the south spans 500 kilometers and appears superposed on an older crater of similar size.  The dark material is seen increasingly coating the easternmost part of Iapetus, darkening craters and highlands alike.  A leading hypothesis is that the dark material is mostly a form of carbon-rich soil leftover from when relatively warm but dirty ice sublimates.  An initial coating of this dark material may have been effectively painted on by the accretion of meteor-liberated debris from other moons.   Jigsaw Moon: Astronomy Puzzle of the Day",
        mediaType = SpaceMediaType.Image,
        url = "https://apod.nasa.gov/apod/image/2607/iapetus4_cassini_960.jpg",
        hdUrl = "https://apod.nasa.gov/apod/image/2607/iapetus4_cassini_4100.jpg",
    )
}