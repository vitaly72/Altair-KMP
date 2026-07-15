package app.vitaliy.altair.feature.dashboard.presentation

import app.vitaliy.altair.domain.model.LaunchModel

data class LaunchesUiState(
    val isLoading: Boolean,
    val launches: List<LaunchModel>,
)