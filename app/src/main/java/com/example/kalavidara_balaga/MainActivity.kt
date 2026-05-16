package com.example.kalavidara_balaga

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.kalavidara_balaga.model.Troupe
import com.example.kalavidara_balaga.model.UserRole
import com.example.kalavidara_balaga.ui.screens.*
import com.example.kalavidara_balaga.ui.theme.KalavidaraBalagaTheme
import com.example.kalavidara_balaga.viewmodel.TroupeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KalavidaraBalagaTheme {
                MainApp()
            }
        }
    }
}

@Composable
fun MainApp(viewModel: TroupeViewModel = viewModel()) {
    var userRole by remember { mutableStateOf(UserRole.NONE) }
    var selectedTroupe by remember { mutableStateOf<Troupe?>(null) }
    var showRegistration by remember { mutableStateOf(false) }

    val canGoBack = userRole != UserRole.NONE || selectedTroupe != null || showRegistration
    // Handle back button for system back press
    BackHandler(enabled = canGoBack) {
        when {
            selectedTroupe != null -> selectedTroupe = null
            showRegistration -> showRegistration = false
            userRole != UserRole.NONE -> userRole = UserRole.NONE
        }
    }

    when {
        userRole == UserRole.NONE -> {
            RoleSelectionScreen(onRoleSelected = { userRole = it })
        }
        userRole == UserRole.ARTIST -> {
            if (showRegistration) {
                RegisterTroupeScreen(
                    viewModel = viewModel,
                    onBack = { showRegistration = false }
                )
            } else {
                ArtistDashboard(
                    onRegisterClick = { showRegistration = true },
                    onLogout = { userRole = UserRole.NONE }
                )
            }
        }
        userRole == UserRole.EVENT_ORGANIZER -> {
            if (selectedTroupe == null) {
                HomeScreen(
                    viewModel = viewModel,
                    onTroupeClick = { selectedTroupe = it },
                    onBack = { userRole = UserRole.NONE }
                )
            } else {
                DetailScreen(
                    troupe = selectedTroupe!!,
                    onBack = { selectedTroupe = null }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtistDashboard(onRegisterClick: () -> Unit, onLogout: () -> Unit) {
    // A simple dashboard for artists to manage their profiles
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Artist Dashboard") },
                navigationIcon = {
                    IconButton(onClick = onLogout) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back to Role Selection"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Welcome, Artist!", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = onRegisterClick, modifier = Modifier.fillMaxWidth()) {
                Text("Register New Troupe Profile")
            }
            Spacer(modifier = Modifier.height(16.dp))
            TextButton(onClick = onLogout) {
                Text("Switch Role / Logout")
            }
        }
    }
}
