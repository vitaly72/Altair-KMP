package app.vitaliy.altair.data.repository

import app.vitaliy.altair.data.datasource.LaunchesRemoteDataSource
import app.vitaliy.altair.di.scope.AppScope
import app.vitaliy.altair.domain.model.LaunchModel
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn

@Inject
@ContributesBinding(AppScope::class)
@SingleIn(AppScope::class)
class NetworkFirstLaunchesRepository(
    private val launchesRemoteDataSource: LaunchesRemoteDataSource,
) : LaunchesRepository {

    override suspend fun getUpcomingLaunches(): List<LaunchModel> {
        return launchesRemoteDataSource.getUpcomingLaunches()
    }
}