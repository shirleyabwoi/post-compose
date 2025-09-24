package com.mosaic.postcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.mosaic.postcompose.screens.AppNavigation
import com.mosaic.postcompose.screens.PostScreen
import com.mosaic.postcompose.ui.theme.PostComposeTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PostComposeTheme {
                Surface(modifier = Modifier.fillMaxSize().safeContentPadding()){
                    AppNavigation()

                }
            }
        }
    }
}

