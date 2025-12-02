package com.example.lostfound.model.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.lostfound.model.Post
import com.example.lostfound.model.viewmodel.LostFoundViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: LostFoundViewModel, onAddClick: () -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Biuro Rzeczy Znalezionych") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Icon(Icons.Default.Add, contentDescription = "Dodaj")
            }
        }
    ) { paddingValues ->

        LazyColumn(
            contentPadding = paddingValues,
            modifier = Modifier.fillMaxSize().padding(16.dp)
        ) {
            items(viewModel.posts) { post ->
                PostItemCard(post)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}


@Composable
fun PostItemCard(post: Post) {
    Card(
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(

            containerColor = if (post.type == "FOUND") Color(0xFFE8F5E9) else Color(0xFFFFEBEE)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = getIconForCategory(post.category),
                contentDescription = null,
                modifier = Modifier.size(40.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = post.title, style = MaterialTheme.typography.titleMedium)
                Text(text = post.description, style = MaterialTheme.typography.bodySmall)

            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable

fun AddPostScreen(viewModel: LostFoundViewModel, onBack: () -> Unit) {

    var title by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var contact by remember { mutableStateOf("") }
    var isLost by remember { mutableStateOf(true) }
    val categories = listOf("KLUCZE", "PORTFEL", "TELEFON", "ZWIERZAK", "INNE")
    var selectedCategory by remember { mutableStateOf(categories[0]) }


    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Dodaj ogłoszenie") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Wróć"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Typ: ", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.width(8.dp))
                FilterChip(
                    selected = isLost,
                    onClick = { isLost = true },
                    label = { Text("ZGUBIONE") },
                    leadingIcon = { if (isLost) Icon(Icons.Default.Check, null) }
                )
                Spacer(modifier = Modifier.width(8.dp))
                FilterChip(
                    selected = !isLost,
                    onClick = { isLost = false },
                    label = { Text("ZNALEZIONE") },
                    leadingIcon = { if (!isLost) Icon(Icons.Default.Check, null) }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Co to jest?") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Opis") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = contact, onValueChange = { contact = it }, label = { Text("Kontakt") }, modifier = Modifier.fillMaxWidth())

            Spacer(modifier = Modifier.height(24.dp))
            Text("Kategoria:", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))


            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                categories.forEach { cat ->
                    FilledIconToggleButton(
                        checked = selectedCategory == cat,
                        onCheckedChange = { selectedCategory = cat }
                    ) {
                        Icon(getIconForCategory(cat), contentDescription = cat)
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = {
                    viewModel.addPost(title, desc, selectedCategory, if (isLost) "LOST" else "FOUND", contact) {
                        onBack()
                    }
                },
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text("OPUBLIKUJ OGŁOSZENIE")
            }
        }
    }
}

fun getIconForCategory(category: String): ImageVector {
    return when (category) {
        "KLUCZE" -> Icons.Default.VpnKey
        "PORTFEL" -> Icons.Default.AccountBalanceWallet
        "TELEFON" -> Icons.Default.Smartphone
        "ZWIERZAK" -> Icons.Default.Pets
        "DOKUMENTY" -> Icons.Default.Description
        else -> Icons.Default.HelpOutline
    }
}