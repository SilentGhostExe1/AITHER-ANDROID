package com.aithergroup.aither

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.aithergroup.aither.navigation.AitherApp
import com.aithergroup.aither.ui.theme.AitherTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AitherTheme {
                AitherApp()
            }
        }
    }
}
