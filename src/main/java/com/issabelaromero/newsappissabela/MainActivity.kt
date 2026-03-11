package com.issabelaromero.newsappissabela

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.issabelaromero.newsappissabela.screens.NewsScreen
import com.issabelaromero.newsappissabela.ui.theme.NewsAppIssabelaTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            NewsAppIssabelaTheme {

                NewsScreen()

            }
        }
    }
}