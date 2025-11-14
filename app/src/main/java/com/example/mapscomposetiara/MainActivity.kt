package com.example.mapscomposetiara

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.mapscomposetiara.ui.theme.MapsComposeTiaraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MapsComposeTiaraTheme {
                MapsScreen()
            }
        }
    }
}