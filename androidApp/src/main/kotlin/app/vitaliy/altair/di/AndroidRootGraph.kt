package app.vitaliy.altair.di

import android.content.Context
import app.vitaliy.altair.data.di.DataProviders
import app.vitaliy.altair.di.scope.AppScope
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Provides

@DependencyGraph(
    scope = AppScope::class,
    bindingContainers = [DataProviders::class],
)
interface AndroidRootGraph : RootGraph {

    @DependencyGraph.Factory
    fun interface Factory {
        fun create(@Provides context: Context): AndroidRootGraph
    }
}