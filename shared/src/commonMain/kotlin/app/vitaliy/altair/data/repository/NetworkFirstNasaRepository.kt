package app.vitaliy.altair.data.repository

import app.vitaliy.altair.data.datasource.NasaRemoteDataSource
import app.vitaliy.altair.di.scope.AppScope
import app.vitaliy.altair.domain.model.DailySpaceMedia
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn

@Inject
@ContributesBinding(AppScope::class)
@SingleIn(AppScope::class)
class NetworkFirstNasaRepository(
    private val nasaRemoteDataSource: NasaRemoteDataSource,
) : NasaRepository {

    override suspend fun getDailySpaceMedia(): DailySpaceMedia {
        return nasaRemoteDataSource.getDailySpaceMedia()
    }
}