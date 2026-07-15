package app.vitaliy.altair.data.datasource

import app.vitaliy.altair.domain.model.DailySpaceMedia
import dev.zacsweers.metro.Inject

@Inject
class NasaLocalDataSource() {

    private val dailySpaceMedias = mutableListOf<DailySpaceMedia>()

    fun getDailySpaceMedia(): DailySpaceMedia? {
        return dailySpaceMedias.firstOrNull()
    }

    fun setDailySpaceMedia(dailySpaceMedia: DailySpaceMedia) {
        dailySpaceMedias.add(dailySpaceMedia)
    }
}