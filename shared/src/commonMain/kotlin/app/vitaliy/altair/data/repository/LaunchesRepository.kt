package app.vitaliy.altair.data.repository

import app.vitaliy.altair.domain.model.LaunchModel

interface LaunchesRepository {
    suspend fun getUpcomingLaunches(): List<LaunchModel>
}
