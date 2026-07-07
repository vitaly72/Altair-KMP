package app.vitaliy.altair

import android.app.Application
import app.vitaliy.altair.di.AndroidRootGraph
import app.vitaliy.altair.di.RootGraph
import dev.zacsweers.metro.createGraphFactory

class AltairApplication : Application() {

    val graph: RootGraph by lazy {
        createGraphFactory<AndroidRootGraph.Factory>().create(applicationContext)
    }
}