package app.vitaliy.altair.feature.dailyspacemedia.presentation

import app.vitaliy.altair.domain.model.DailySpaceMedia

sealed class DailySpaceMediaUiState {
    object Loading : DailySpaceMediaUiState()
    data class Success(val dailySpaceMedia: DailySpaceMedia) : DailySpaceMediaUiState()
    data class Error(val message: String) : DailySpaceMediaUiState()
}