package com.example.ebookadminb3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.ebookadminb3.ui.nav.NavApp
import com.example.ebookadminb3.ui.screens.DeleteBooksScreen
import com.example.ebookadminb3.ui.theme.EbookAdminB3Theme
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EbookAdminB3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    AddBooksScreen(modifier = Modifier.padding(innerPadding))
                    NavApp(modifier = Modifier.padding(innerPadding))
                }

            }
        }
    }
}

