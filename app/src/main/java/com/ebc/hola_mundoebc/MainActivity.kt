package com.ebc.hola_mundoebc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ebc.hola_mundoebc.components.LikeButton
import com.ebc.hola_mundoebc.components.ThemeToggleIcon
import com.ebc.hola_mundoebc.ui.theme.Hola_mundoEbcTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            var dark by rememberSaveable { mutableStateOf(false) }

            Hola_mundoEbcTheme(darkTheme = dark, dynamicColor = true) {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(
                            title = {Text(text = "¡Hola mundo!")},
                            actions = {
                                ThemeToggleIcon(
                                    isDark = dark,
                                    onToggle = { dark = !dark }
                                )
                            }
                        )
                    }
                ) { innerPadding ->
                    /*ThemeToggleIcon(
                        isDark = dark,
                        onToggle = { dark = !dark },
                        modifier = Modifier.padding(innerPadding)
                        )*/
                    LikeButton(
                        modifier =
                            Modifier.padding(innerPadding)
                                .fillMaxSize()
                    )
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun Greeting(name: String = "Armando",
             modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

