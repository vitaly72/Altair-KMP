package app.vitaliy.altair.feature.dashboard.presentation

import app.vitaliy.altair.domain.model.DailySpaceMedia

sealed interface DashboardUiState {
    data object Loading : DashboardUiState
    data class Success(val dailySpaceMedia: DailySpaceMedia) : DashboardUiState
}