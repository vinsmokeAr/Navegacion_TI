package com.example.navegacionretrofit

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.navegacionretrofit.ui.viewmodel.CharacterViewModel

@Composable
fun TransformationDetailScreen(transformationId: Int, viewModel: CharacterViewModel = viewModel()) {
    val transformation by viewModel.selectedTransformation.collectAsState()

    LaunchedEffect(transformationId) {
        viewModel.getTransformationById(transformationId)
    }

    transformation?.let {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            AsyncImage(
                model = it.image,
                contentDescription = it.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = it.name, style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Ki: ${it.ki}", style = MaterialTheme.typography.bodyLarge)
        }
    }
}