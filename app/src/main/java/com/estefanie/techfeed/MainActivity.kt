package com.estefanie.techfeed

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.estefanie.techfeed.ui.screens.FeedScreen
import com.estefanie.techfeed.ui.theme.MyTechFeedTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyTechFeedTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    FeedScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}