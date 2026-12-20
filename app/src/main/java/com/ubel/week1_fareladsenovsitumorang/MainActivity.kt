package com.ubel.week1_fareladsenovsitumorang

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ubel.week1_fareladsenovsitumorang.ui.theme.Week1FarelAdsenovSitumorangTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Week1FarelAdsenovSitumorangTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Farel Adsenov Situmorang",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!\nNIM: 103012500244",
        modifier = modifier
    )
}

@Preview(showBackground = true, showSystemUi = true, device = "id:pixel_7")
@Composable
fun GreetingPreview() {
    Week1FarelAdsenovSitumorangTheme {
        Greeting("Farel Adsenov Situmorang")
    }
}