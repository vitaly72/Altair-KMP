package app.vitaliy.altair.feature.dailyspacemedia.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.vitaliy.altair.data.repository.NasaRepository
import app.vitaliy.altair.di.ViewModelKey
import app.vitaliy.altair.di.scope.AppScope
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.binding
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@Inject
@ViewModelKey(DailySpaceMediaViewModel::class)
@ContributesIntoMap(AppScope::class, binding = binding<ViewModel>())
class DailySpaceMediaViewModel(
    private val nasaRepository: NasaRepository,
) : ViewModel() {

    val dailySpaceMediaState: StateFlow<DailySpaceMediaUiState>
        field = MutableStateFlow<DailySpaceMediaUiState>(DailySpaceMediaUiState.Loading)

    init {
        viewModelScope.launch {
            try {
                val data = nasaRepository.getDailySpaceMedia()
                dailySpaceMediaState.value = DailySpaceMediaUiState.Success(data)
            } catch (_: Exception) {
                dailySpaceMediaState.value =
                    DailySpaceMediaUiState.Error("Failed to load daily space media")
            }
        }
    }
}