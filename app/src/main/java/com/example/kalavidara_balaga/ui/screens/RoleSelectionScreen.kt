package com.example.kalavidara_balaga.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.kalavidara_balaga.model.UserRole

@Composable
fun RoleSelectionScreen(onRoleSelected: (UserRole) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Welcome to Kalavidara Balaga", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Choose your role to continue", style = MaterialTheme.typography.bodyLarge)
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Button(
            onClick = { onRoleSelected(UserRole.ARTIST) },
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text("I am a Folk Artist / Troupe Lead")
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        OutlinedButton(
            onClick = { onRoleSelected(UserRole.EVENT_ORGANIZER) },
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text("I am an Event Organizer")
        }
    }
}
