package com.example.apimvmapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.apimvmapp.ui.viewmodel.RickViewModel

@Composable
fun RickScreen(viewModel: RickViewModel) {

    LazyColumn {
        items(viewModel.characters) { character ->

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {

                AsyncImage(
                    model = character.image,
                    contentDescription = character.name,
                    modifier = Modifier.size(80.dp)
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(text = character.name)
                    Text(text = character.species)
                    Text(text = character.status)
                }
            }
        }
    }
}