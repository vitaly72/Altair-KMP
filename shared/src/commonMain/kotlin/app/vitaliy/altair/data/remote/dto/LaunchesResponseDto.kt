package app.vitaliy.altair.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
data class LaunchesResponseDto(
    @SerialName("count") val count: Int = 0,
    @SerialName("next") val next: String? = null,
    @SerialName("previous") val previous: String? = null,
    @SerialName("results") val results: List<LaunchDto> = emptyList(),
)

@Serializable
data class LaunchDto(
    @SerialName("id") val id: String,
    @SerialName("name") val name: String,
    @SerialName("net") val net: Instant,
    @SerialName("status") val status: LaunchStatusDto? = null,
    @SerialName("image") val image: LaunchImageDto? = null,
)

@Serializable
data class LaunchImageDto(
    @SerialName("id") val id: Int,
    @SerialName("name") val name: String,
    @SerialName("image_url") val imageUrl: String,
    @SerialName("thumbnail_url") val thumbnailUrl: String,
    @SerialName("credit") val credit: String? = null,
)


@Serializable
data class LaunchStatusDto(
    @SerialName("name") val name: String,
    @SerialName("abbrev") val abbreviation: String,
    @SerialName("description") val description: String,
)