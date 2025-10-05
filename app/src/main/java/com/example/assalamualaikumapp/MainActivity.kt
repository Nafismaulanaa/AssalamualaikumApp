package com.example.assalamualaikumapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.assalamualaikumapp.ui.theme.AssalamualaikumAppTheme
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AssalamualaikumAppTheme {
                AssalamualaikumApp()
            }
        }
    }
}

@Composable
fun AssalamualaikumApp() {
    var name by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFFFF))
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Masukkan nama Anda") },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF0156FB),
                unfocusedBorderColor = Color.Gray,
                cursorColor = Color(0xFF0156FB)
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { message = "Assalamualaikum $name" },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF0156FB),
                contentColor = Color.White
            )
        ) {
            Text("Greet")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = message,
            color = Color(0xFF0156FB),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AssalamualaikumAppTheme {
        AssalamualaikumApp()
    }
}
