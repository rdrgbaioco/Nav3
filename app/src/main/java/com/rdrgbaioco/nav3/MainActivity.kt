package com.rdrgbaioco.nav3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.rdrgbaioco.nav3.navigation.RouteGraph
import com.rdrgbaioco.nav3.ui.theme.Nav3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Nav3Theme {
                RouteGraph()
            }
        }
    }
}