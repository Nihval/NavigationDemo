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
fun Welcome(onNavigation: (NavKey) -> Unit, name: String) {
    Screen {
        Text("Welcome $name", style = MaterialTheme.typography.headlineSmall)
        Button(onClick = { onNavigation(ProfileScreen) }) { Text("Set up your Profile") }
    }
}
