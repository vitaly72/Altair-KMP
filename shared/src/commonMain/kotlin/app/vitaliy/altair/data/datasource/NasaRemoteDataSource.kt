package app.vitaliy.altair.data.datasource

import app.vitaliy.altair.data.remote.api.NasaApi
import app.vitaliy.altair.domain.model.DailySpaceMedia
import app.vitaliy.altair.domain.model.SpaceMediaType
import dev.zacsweers.metro.Inject
import kotlinx.datetime.LocalDate

@Inject
class NasaRemoteDataSource(private val nasaApiService: NasaApi) {

    suspend fun getDailySpaceMedia(): DailySpaceMedia {
        val result = nasaApiService.getApod()

        return DailySpaceMedia(
            title = result.title,
            date = LocalDate.parse(result.date),
            explanation = result.explanation,
            mediaType = when (result.mediaType) {
                "image" -> SpaceMediaType.Image
                "video" -> SpaceMediaType.Video
                else -> SpaceMediaType.Unknown
            },
            url = result.url,
            hdUrl = result.hdUrl
        )
    }
}