package app.vitaliy.altair

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import app.vitaliy.altair.di.AndroidRootGraph

class MainActivity : ComponentActivity() {

    private val graph by lazy { (application as AltairApplication).graph as AndroidRootGraph }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            AltairApp(graph)
        }
    }
}