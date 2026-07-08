package app.vitaliy.altair.domain.model

import kotlin.time.Instant

data class LaunchModel(
    val id: String,
    val name: String,
    val net: Instant,
    val status: LaunchStatusModel,
    val image: LaunchImageModel,
)

data class LaunchImageModel(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val thumbnailUrl: String,
    val credit: String,
)

data class LaunchStatusModel(
    val name: String,
    val abbreviation: String,
    val description: String,
)
