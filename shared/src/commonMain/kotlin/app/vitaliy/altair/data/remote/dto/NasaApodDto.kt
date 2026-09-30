package app.vitaliy.altair.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NasaApodDto(
    @SerialName("date") val date: String,
    @SerialName("post_id") val postId: Long? = null,
    @SerialName("title") val title: String,
    @SerialName("permalink") val permalink: String? = null,
    @SerialName("media_type") val mediaType: String,
    @SerialName("explanation") val explanation: String = "",
    @SerialName("url") val url: String? = null,
    @SerialName("hdurl") val hdUrl: String? = null,
)