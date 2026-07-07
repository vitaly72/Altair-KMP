package app.vitaliy.altair.domain.model

import kotlinx.datetime.LocalDate

data class DailySpaceMedia(
    val title: String,
    val date: LocalDate,
    val explanation: String,
    val mediaType: SpaceMediaType,
    val url: String,
    val hdUrl: String?,
)

enum class SpaceMediaType {
    Image,
    Video,
    Unknown
}