package com.indioalba.moviesapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import com.indioalba.moviesapp.ui.screens.home.HomeScreen
import com.indioalba.moviesapp.ui.theme.MoviesAppTheme
import com.indioalba.moviesapp.ui.AppNavigation

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MoviesAppTheme {
                MoviesAppTheme {
                    Surface {
                        AppNavigation()
                    }
                }
            }
        }
    }
}

