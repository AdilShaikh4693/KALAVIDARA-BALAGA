package com.example.kalavidara_balaga.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kalavidara_balaga.model.Troupe
import com.example.kalavidara_balaga.ui.components.TroupeCard
import com.example.kalavidara_balaga.viewmodel.TroupeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: TroupeViewModel,
    onTroupeClick: (Troupe) -> Unit,
    onBack: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedDistrict by remember { mutableStateOf("") }
    
    val troupes by viewModel.troupes.collectAsState()
    val filteredTroupes by remember(searchQuery, selectedDistrict, troupes) {
        derivedStateOf {
            viewModel.getFilteredTroupes(selectedDistrict, searchQuery)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Kalavidara Balaga") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues)) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                label = { Text("Search Art Type or Name") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) }
            )
            
            // District Filter (Simple TextField for now, can be a dropdown)
            OutlinedTextField(
                value = selectedDistrict,
                onValueChange = { selectedDistrict = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                label = { Text("Filter by District") }
            )

            val isLoading by viewModel.isLoading.collectAsState()
            if (isLoading) {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(8.dp)
            ) {
                items(filteredTroupes) { troupe ->
                    TroupeCard(troupe = troupe, onClick = { onTroupeClick(troupe) })
                }
            }
        }
    }
}
