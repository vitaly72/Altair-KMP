package app.vitaliy.altair.feature.dashboard.presentation

import app.vitaliy.altair.domain.model.DailySpaceMedia
import app.vitaliy.altair.domain.model.LaunchModel

data class DailySpaceMediaUiState(
    val isLoading: Boolean,
    val dailySpaceMedia: DailySpaceMedia? = null,
)

data class LaunchesUiState(
    val isLoading: Boolean,
    val launches: List<LaunchModel>,
)