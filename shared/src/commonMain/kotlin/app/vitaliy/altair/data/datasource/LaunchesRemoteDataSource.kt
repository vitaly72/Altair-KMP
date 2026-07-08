package app.vitaliy.altair.data.datasource

import app.vitaliy.altair.data.remote.api.LaunchesApi
import app.vitaliy.altair.domain.model.LaunchImageModel
import app.vitaliy.altair.domain.model.LaunchModel
import app.vitaliy.altair.domain.model.LaunchStatusModel
import dev.zacsweers.metro.Inject

@Inject
class LaunchesRemoteDataSource(private val launchesApi: LaunchesApi) {

    suspend fun getUpcomingLaunches(): List<LaunchModel> {
        val result = launchesApi.getUpcomingLaunches()

        return result.results.mapNotNull { launchDto ->
            val status = launchDto.status ?: return@mapNotNull null
            val image = launchDto.image ?: return@mapNotNull null

            LaunchModel(
                id = launchDto.id,
                name = launchDto.name,
                net = launchDto.net,
                status = status.let { statusDto ->
                    LaunchStatusModel(
                        name = statusDto.name,
                        abbreviation = statusDto.abbreviation,
                        description = statusDto.description,
                    )
                },
                image = image.let { image ->
                    LaunchImageModel(
                        id = image.id,
                        name = image.name,
                        imageUrl = image.imageUrl,
                        thumbnailUrl = image.thumbnailUrl,
                        credit = image.credit ?: "Unknown",
                    )
                }
            )
        }
    }
}