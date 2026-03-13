package com.example.businesscardapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

// ------------------------------
// Extension Functions
// ------------------------------

// Adds exclamation mark
fun String.addExclamation(): String = "$this!"

// Converts sentence to Title Case
fun String.toTitleCase(): String {
    return this.split(" ").joinToString(" ") { word ->
        word.replaceFirstChar { it.uppercase() }
    }
}

// Basic email validation
fun String.isValidEmail(): Boolean {
    return this.contains("@") && this.contains(".") && this.length > 5
}

// ------------------------------
// Compose UI
// ------------------------------

@Composable
fun WelcomeScreen(userName: String) {
    Text(
        text = userName.toTitleCase().addExclamation(),
        style = MaterialTheme.typography.headlineMedium
    )
}

@Composable
fun EmailInput() {

    var email by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                errorMessage =
                    if (!it.isValidEmail() && it.isNotEmpty()) {
                        "Invalid email format"
                    } else ""
            },
            isError = errorMessage.isNotEmpty(),
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        if (errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

// Preview for testing
@Preview(showBackground = true)
@Composable
fun PreviewScreen() {
    Column {
        WelcomeScreen(userName = "abhinav krishna")
        Spacer(modifier = Modifier.height(16.dp))
        EmailInput()
    }
}