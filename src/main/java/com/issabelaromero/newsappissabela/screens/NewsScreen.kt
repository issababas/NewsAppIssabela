package com.issabelaromero.newsappissabela.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.ui.graphics.Color
import com.issabelaromero.newsappissabela.components.NewsCard
import com.issabelaromero.newsappissabela.model.newsList

@Composable
fun NewsScreen() {

    Column {

        SearchBar()

        Tabs()

        LatestNews()

        WorldNews()
    }
}

@Composable
fun SearchBar() {

    var text by remember { mutableStateOf("") }

    TextField(
        value = text,
        onValueChange = { text = it },
        placeholder = { Text("Buscar") },

        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Buscar"
            )
        },

        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),

        shape = RoundedCornerShape(20.dp)
    )
}

@Composable
fun Tabs() {

    Row(
        modifier = Modifier.padding(horizontal = 16.dp)
    ) {

        Text(
            text = "Noticias",
            modifier = Modifier.padding(end = 16.dp)
        )

        Text(
            text = "Eventos",
            modifier = Modifier.padding(end = 16.dp),
            color = Color.Gray
        )

        Text(
            text = "Clima",
            color = Color.Gray
        )
    }
}

@Composable
fun LatestNews() {

    Column {

        Text(
            text = "Últimas noticias",
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.titleMedium
        )

        LazyRow(
            contentPadding = PaddingValues(start = 12.dp, end = 12.dp)
        ) {

            items(newsList) { news ->

                NewsCard(
                    news = news,
                    showImage = false
                )

            }
        }
    }
}

@Composable
fun WorldNews() {

    Column {

        Text(
            text = "Alrededor del mundo",
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.titleMedium
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(8.dp)
        ) {

            items(newsList) { news ->

                NewsCard(
                    news = news,
                    showImage = true
                )

            }
        }
    }
}