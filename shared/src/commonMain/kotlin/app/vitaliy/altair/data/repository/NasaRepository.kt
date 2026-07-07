package app.vitaliy.altair.data.repository

import app.vitaliy.altair.domain.model.DailySpaceMedia

interface NasaRepository {
    suspend fun getDailySpaceMedia(): DailySpaceMedia
}