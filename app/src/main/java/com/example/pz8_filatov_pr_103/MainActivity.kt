package com.example.pz8_filatov_pr_103
import com.example.pz8_filatov_pr_103.ui.theme.Pz8_Filatov_PR103Theme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Pz8_Filatov_PR103Theme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        RealTimeClock()
                        Spacer(modifier = Modifier.height(24.dp))
                        CurrentDate()
                    }
                }
            }
        }
    }
}

@Composable
fun RealTimeClock() {
    var currentTime by remember { mutableStateOf(Date()) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(1000L)
            currentTime = Date()
        }
    }

    val formatter = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
    Text(text = formatter.format(currentTime), fontSize = 36.sp)
}

@Composable
fun CurrentDate() {
    val today = Date()
    val formatter = SimpleDateFormat("d MMMM yyyy", Locale("ru"))
    Text(text = formatter.format(today), fontSize = 24.sp)
}