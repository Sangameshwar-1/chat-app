package com.chatapp.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.chatapp.android.navigation.AppNavGraph
import com.chatapp.android.ui.theme.ChatAppTheme
import com.google.accompanist.systemuicontroller.rememberSystemUiController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ChatAppTheme {
                val systemUiController = rememberSystemUiController()
                val useDarkIcons = !MaterialTheme.colorScheme.surface.equals(MaterialTheme.colorScheme.onSurface)
                
                systemUiController.setSystemBarsColor(
                    color = MaterialTheme.colorScheme.surface,
                    darkIcons = useDarkIcons
                )
                
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavGraph()
                }
            }
        }
    }
}
