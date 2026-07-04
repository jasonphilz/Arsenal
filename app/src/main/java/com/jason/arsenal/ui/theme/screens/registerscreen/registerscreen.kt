package com.jason.arsenal.ui.theme.screens.registerscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.jason.arsenal.navigation.ROUTE_LOGIN

private val Terracotta = Color(0xFFB04A2C)
private val OliveGreen = Color(0xFF556B2F)
private val DarkGreen = Color(0xFF1B2412)
private val SoftCream = Color(0xFFF5F5DC)

@Composable
fun RegisterScreen(navController: NavHostController) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkGreen)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "REGISTRATION",
            color = Terracotta,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 4.sp
        )
        
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Full Name", color = SoftCream.copy(alpha = 0.6f)) },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = SoftCream,
                unfocusedTextColor = SoftCream,
                focusedBorderColor = OliveGreen,
                unfocusedBorderColor = OliveGreen.copy(alpha = 0.5f)
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email", color = SoftCream.copy(alpha = 0.6f)) },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = SoftCream,
                unfocusedTextColor = SoftCream,
                focusedBorderColor = OliveGreen,
                unfocusedBorderColor = OliveGreen.copy(alpha = 0.5f)
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Security Key", color = SoftCream.copy(alpha = 0.6f)) },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = SoftCream,
                unfocusedTextColor = SoftCream,
                focusedBorderColor = OliveGreen,
                unfocusedBorderColor = OliveGreen.copy(alpha = 0.5f)
            )
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { /* Handle Register */ },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Terracotta, contentColor = SoftCream)
        ) {
            Text("CREATE ACCOUNT", fontWeight = FontWeight.Bold)
        }

        TextButton(onClick = { navController.navigate(ROUTE_LOGIN) }) {
            Text("Already have credentials? Login", color = OliveGreen)
        }
    }
}

@Preview
@Composable
private fun RegisterPrev() {
    RegisterScreen(rememberNavController())
}
