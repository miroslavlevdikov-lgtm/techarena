package com.techarena.hub

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.techarena.hub.ui.composable.approot.AppRoot
import com.techarena.hub.ui.theme.ProductAppTCHARTheme

class TCHARMainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProductAppTCHARTheme {
                AppRoot()
            }
        }
    }
}