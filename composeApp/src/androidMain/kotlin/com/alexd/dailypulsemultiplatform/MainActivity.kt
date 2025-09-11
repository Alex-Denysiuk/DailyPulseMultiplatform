package com.alexd.dailypulsemultiplatform

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.alexd.dailypulsemultiplatform.acticles.ArticlesViewModel
import com.alexd.dailypulsemultiplatform.screens.ArticlesScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        val articlesViewModel: ArticlesViewModel by viewModels()

        setContent {
            ArticlesScreen(onAboutButtonClick = { },
                articlesViewModel = articlesViewModel )
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    AboutScreen()
}