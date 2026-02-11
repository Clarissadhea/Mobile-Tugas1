package com.example.tugas1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var isDarkMode by remember { mutableStateOf(false) }
            val colorScheme = if (isDarkMode) darkColorScheme() else lightColorScheme()

            MaterialTheme(colorScheme = colorScheme) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GreetingPage(
                        isDark = isDarkMode,
                        onToggleTheme = {isDarkMode = !isDarkMode}
                    )
                }
            }
        }
    }
}
@Composable
fun GreetingPage(isDark: Boolean, onToggleTheme: () -> Unit) {
    var name by remember {mutableStateOf("")}
    var greetResult by remember {mutableStateOf("")}

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (isDark) "Mode Gelap" else "Mode Terang")
                Spacer(modifier = Modifier.width(8.dp))

            Switch(
                checked = isDark,
                onCheckedChange = {onToggleTheme()},
            )
        }
        Spacer(modifier = Modifier.height(30.dp))

        OutlinedTextField(
            value = name,
            onValueChange = {name = it},
            label = {Text("Masukkan Nama")},
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                greetResult = if (name.isNotBlank()) "Hello $name!" else "Tolong isi nama"
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Sapa")
        }
        Spacer(modifier = Modifier.height(30.dp))

        if (greetResult.isNotEmpty()) {
            Text(
                text = greetResult,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}