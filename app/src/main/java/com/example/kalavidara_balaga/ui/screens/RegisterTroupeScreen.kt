package com.example.kalavidara_balaga.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.kalavidara_balaga.model.Troupe
import com.example.kalavidara_balaga.viewmodel.TroupeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterTroupeScreen(viewModel: TroupeViewModel, onBack: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var artForm by remember { mutableStateOf("") }
    var district by remember { mutableStateOf("") }
    var contact by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var equipment by remember { mutableStateOf("") }
    
    var imageUri1 by remember { mutableStateOf<String?>(null) }
    var imageUri2 by remember { mutableStateOf<String?>(null) }
    var imageUri3 by remember { mutableStateOf<String?>(null) }

    val launcher1 = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { imageUri1 = it?.toString() }
    val launcher2 = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { imageUri2 = it?.toString() }
    val launcher3 = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { imageUri3 = it?.toString() }
    
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Complete Your Profile") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(16.dp)
        ) {
            Text("Troupe Details", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            
            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Troupe Name") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = artForm, onValueChange = { artForm = it }, label = { Text("Art Form") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = district, onValueChange = { district = it }, label = { Text("District") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = contact, onValueChange = { contact = it }, label = { Text("Contact Number") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Describe your troupe") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
            OutlinedTextField(value = equipment, onValueChange = { equipment = it }, label = { Text("Instruments/Equipment List") }, modifier = Modifier.fillMaxWidth())
            
            Spacer(modifier = Modifier.height(24.dp))
            Text("Troupe Photos (Important for Verification)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color(0xFF2E7D32))
            Spacer(modifier = Modifier.height(8.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                ImageUploadBox("Group", imageUri1) { launcher1.launch("image/*") }
                ImageUploadBox("Instruments", imageUri2) { launcher2.launch("image/*") }
                ImageUploadBox("Performance", imageUri3) { launcher3.launch("image/*") }
            }

            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = {
                    val portfolioList = listOfNotNull(imageUri1, imageUri2, imageUri3)
                    val newTroupe = Troupe(
                        name = name,
                        artForm = artForm,
                        district = district,
                        leadContact = contact,
                        description = description,
                        equipment = equipment,
                        groupPhotoUrl = imageUri1 ?: "https://res.cloudinary.com/dozh3rdxv/image/upload/v1/sample.jpg",
                        portfolioUrls = portfolioList
                    )
                    viewModel.registerTroupe(newTroupe)
                    onBack()
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE57373)),
                enabled = name.isNotBlank() && artForm.isNotBlank()
            ) {
                Text("Save Profile", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun ImageUploadBox(label: String, uri: String?, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(RoundedCornerShape(12.dp))
                .border(1.dp, Color.Gray, RoundedCornerShape(12.dp))
                .clickable { onClick() },
            contentAlignment = Alignment.Center
        ) {
            if (uri != null) {
                AsyncImage(
                    model = uri,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
                Icon(Icons.Default.AddAPhoto, contentDescription = null, tint = Color.Gray)
            }
        }
        Text(text = label, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 4.dp))
    }
}
