package com.mpl.dailypulse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.mpl.dailypulse.articles.presentation.ArticlesViewmodel
import com.mpl.dailypulse.screens.AboutDevice
import com.mpl.dailypulse.screens.AppScaffold
import com.mpl.dailypulse.screens.ArticlesMainScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        Platform().logSystemInfo()

        setContent {
            AppScaffold()
        }
    }
}
