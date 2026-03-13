package me.camilo.instragramtaller

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import me.camilo.instragramtaller.ui.screens.FeedScreen
import me.camilo.instragramtaller.ui.theme.InstragramTallerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InstragramTallerTheme {
                FeedScreen()
            }
        }
    }
}