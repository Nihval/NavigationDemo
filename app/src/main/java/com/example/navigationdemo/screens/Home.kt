package com.example.navigationdemo.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import androidx.navigation3.runtime.NavKey
import com.example.navigationdemo.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@Composable
fun Screen(content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
        content = content
    )
}

@Composable
fun Home(onNavigation: (NavKey) -> Unit, direct: Boolean, setDirect: (Boolean) -> Unit) {
    var userName by rememberSaveable { mutableStateOf("") }
    Screen {
        CustomTextField("Enter your name", userName) { userName = it }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = direct, onCheckedChange = setDirect)
            Text("«Назад» сразу на главный экран")
        }
        Button(onClick = { onNavigation(WelcomeScreen(userName.trim())) },
            enabled = userName.isNotBlank()) { Text("Register") }
    }
}

@Composable
fun CustomTextField(title: String, textState: String, onTextChange: (String) -> Unit) {
    OutlinedTextField(value = textState, onValueChange = onTextChange,
        label = { Text(title) }, singleLine = true,
        textStyle = MaterialTheme.typography.headlineSmall)
}
