package com.example.cookly.features.favourites

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.cookly.data.favourites.FavouriteEntity

@Composable
fun FavouritesScreen(
    onOpenDetail: (String) -> Unit,
    vm: FavouriteViewModel = viewModel()
) {
    val favourites by vm.favourites.collectAsState()

    if (favourites.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("No favourites yet")
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(favourites) { fav ->
                FavouriteItem(
                    fav = fav,
                    onClick = { onOpenDetail(fav.mealId) }
                )
            }
        }
    }
}

@Composable
private fun FavouriteItem(
    fav: FavouriteEntity,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = fav.thumbnail,
                contentDescription = fav.mealName,
                modifier = Modifier.size(72.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.width(12.dp))
            Column {
                Text(fav.mealName, style = MaterialTheme.typography.titleMedium)
                Text(
                    "Last updated: ${fav.updatedAt}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
