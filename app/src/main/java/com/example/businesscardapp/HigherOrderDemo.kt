package com.example.businesscardapp

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// ------------------------------
// Higher-Order Composable
// ------------------------------

@Composable
fun ActionButton(
    text: String,
    icon: ImageVector,
    enabled: Boolean = true,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        enabled = enabled
    ) {
        Icon(imageVector = icon, contentDescription = null)
        Spacer(Modifier.width(8.dp))
        Text(text)
    }
}

// ------------------------------
// Higher-Order Retry Function
// ------------------------------

suspend fun <T> retryOperation(
    maxAttempts: Int = 3,
    operation: suspend () -> T
): Result<T> {

    repeat(maxAttempts) { attempt ->
        try {
            val result = operation()
            return Result.success(result)
        } catch (e: Exception) {
            if (attempt == maxAttempts - 1) {
                return Result.failure(e)
            }
            delay(500L * (attempt + 1))
        }
    }

    return Result.failure(Exception("Max attempts exceeded"))
}

// ------------------------------
// ViewModel Example
// ------------------------------

class ProfileViewModel : ViewModel() {

    fun saveProfile() {
        viewModelScope.launch {
            val result = retryOperation {
                // Simulated operation
                delay(500)
                "Profile Saved Successfully"
            }

            result.onSuccess {
                println(it)
            }.onFailure {
                println("Error: ${it.message}")
            }
        }
    }

    fun deleteAccount() {
        println("Account Deleted")
    }
}

// ------------------------------
// UI Usage
// ------------------------------

@Composable
fun ProfileScreen(viewModel: ProfileViewModel = ProfileViewModel()) {

    Column(modifier = Modifier.padding(16.dp)) {

        ActionButton(
            text = "Save Profile",
            icon = Icons.Filled.Save,
            onClick = {
                viewModel.saveProfile()
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        ActionButton(
            text = "Delete Account",
            icon = Icons.Filled.Delete,
            onClick = {
                viewModel.deleteAccount()
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProfilePreview() {
    ProfileScreen()
}