package com.jason.arsenal.ui.theme.screens.homescreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.jason.arsenal.navigation.*

// Locally defined colors to fix rendering issues in IDE Previews
private val Terracotta = Color(0xFFB04A2C)
private val OliveGreen = Color(0xFF556B2F)
private val DarkGreen = Color(0xFF1B2412)
private val SoftCream = Color(0xFFF5F5DC)

@Composable
fun HomeScreen(navController: NavHostController) {
    Column(
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(color = DarkGreen),
    ) {
        Spacer(modifier = Modifier.height(80.dp))

        Text(
            text = "ARSENAL COMMAND",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Terracotta,
            letterSpacing = 4.sp
        )

        Spacer(modifier = Modifier.height(40.dp))

        val buttonModifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp, vertical = 6.dp)
        
        val buttonColors = ButtonDefaults.buttonColors(
            containerColor = OliveGreen,
            contentColor = SoftCream
        )

        HomeButton("LOGIN", ROUTE_LOGIN, navController, buttonModifier, buttonColors)
        HomeButton("REGISTER", ROUTE_REGISTER, navController, buttonModifier, buttonColors)
        HomeButton("DASHBOARD", ROUTE_DASHBOARD, navController, buttonModifier, buttonColors)
        HomeButton("ADD PRODUCT", ROUTE_ADD_PRODUCT, navController, buttonModifier, buttonColors)
        HomeButton("VIEW PRODUCTS", ROUTE_VIEW_PRODUCT, navController, buttonModifier, buttonColors)
    }
}

@Composable
fun HomeButton(
    text: String,
    route: String,
    navController: NavHostController,
    modifier: Modifier,
    colors: ButtonColors
) {
    Button(
        onClick = { navController.navigate(route) },
        modifier = modifier,
        colors = colors,
        shape = MaterialTheme.shapes.medium
    ) {
        Text(text = text, letterSpacing = 2.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun Homeprev() {
    HomeScreen(rememberNavController())
}
