package app.vitaliy.altair.feature.dailyspacemedia.presentation

import androidx.lifecycle.ViewModel
import app.vitaliy.altair.data.repository.NasaRepository
import app.vitaliy.altair.di.ViewModelKey
import app.vitaliy.altair.di.scope.AppScope
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.binding

@Inject
@ViewModelKey(DailySpaceMediaViewModel::class)
@ContributesIntoMap(AppScope::class, binding = binding<ViewModel>())
class DailySpaceMediaViewModel(
    private val nasaRepository: NasaRepository,
) : ViewModel() {
}