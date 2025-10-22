package com.example.coffeeshops

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.navigation.NavController
import androidx.navigation.NavHostController

@Composable
fun PantallaMain(modifier: Modifier, navController: NavHostController) {
    Column(
        modifier = modifier.fillMaxSize()
    ) {
        Text(
            text = "PRUEBA"
        )
    }
}