package com.example.navigationdemo

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.*
import androidx.navigation3.ui.NavDisplay
import com.example.navigationdemo.screens.*
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { App() }
    }
}

@Preview(showBackground = true)
@Composable
fun App() {
    MaterialTheme {
        Surface(Modifier.fillMaxSize()) {
            Box(Modifier.safeDrawingPadding().imePadding().padding(16.dp)) { MainScreen() }
        }
    }
}

@Composable
fun MainScreen() {
    val backStack = rememberNavBackStack(HomeScreen)
    val onNavigation: (NavKey) -> Unit = { backStack.add(it) }
    val onClearBackStack: () -> Unit = {
        while (backStack.size > 1) backStack.removeLastOrNull()
    }
    var direct by rememberSaveable { mutableStateOf(true) }
    NavDisplay(
        backStack = backStack,
        onBack = { if (direct) onClearBackStack()
            else if (backStack.size > 1) backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<HomeScreen> { Home(onNavigation, direct) { direct = it } }
            entry<WelcomeScreen> { key -> Welcome(onNavigation, key.name) }
            entry<ProfileScreen> { Profile(onClearBackStack) }
        }
    )
}
