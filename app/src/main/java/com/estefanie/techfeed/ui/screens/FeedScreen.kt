package com.estefanie.techfeed.ui.screens

/*
* RESPUESTAS RUTA B:
* 1. Al quitar el weight(1f), la columna intenta ocupar
* todo el ancho natural de sus textos. Si el título es muy largo, empujará la miniatura fuera de la
* pantalla. El Weight obliga a la columna a usar solo el espacio que sobra, respetando los 80dp fijos de la miniatura.
* 2. Recibir un Modifier por parámetro permite reutilizar el componente.
* Si el componente fijara su propio padding internamente, no podríamos adaptarlo si otra
* pantalla requiere que el artículo esté más pegado a los bordes o tenga un color de fondo distinto desde afuera.
*/

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.estefanie.techfeed.data.ArticleData
import com.estefanie.techfeed.ui.components.ArticleItem
import com.estefanie.techfeed.ui.components.TabsRow
import com.estefanie.techfeed.ui.components.TopBar
import androidx.compose.runtime.remember


@Composable
fun FeedScreen(modifier: Modifier = Modifier) {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var showShortReadsOnly by rememberSaveable { mutableStateOf(false) }
    var selectedTab by rememberSaveable { mutableStateOf("Para ti") }

    // PRUEBAs
    var applauseCount by rememberSaveable { mutableStateOf(0) }

    val filteredArticles = ArticleData.articles.filter { article ->
        val matchesQuery = article.title.contains(searchQuery, ignoreCase = true)
                article.author.contains(searchQuery, ignoreCase = true)
        val matchesShortRead = !showShortReadsOnly || article.readTimeMinutes <= 5
        val matchesTab = when (selectedTab) {
            "Siguiendo" -> article.isAuthorFollowed
            "Destacados" -> article.isFeatured
            else -> true
        }
        matchesQuery && matchesShortRead && matchesTab
    }
    val resultCount = filteredArticles.size

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        TopBar()

        Spacer(modifier = Modifier.height(24.dp))
        TabsRow(selectedTab = selectedTab, onTabSelected = { selectedTab = it })

        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Buscar por título o autor") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(checked = showShortReadsOnly, onCheckedChange = { showShortReadsOnly = it })
            Spacer(modifier = Modifier.width(8.dp))
            Text("Solo lecturas cortas")
            Spacer(modifier = Modifier.weight(1f))
            Text("$resultCount resultados")
        }

        Spacer(modifier = Modifier.height(8.dp))
        TextButton(onClick = { applauseCount++ }) {
            Text("Aplaudir · $applauseCount")
        }

        Spacer(modifier = Modifier.height(16.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(Color.LightGray)
        )
        Spacer(modifier = Modifier.height(16.dp))

        if (filteredArticles.isEmpty()) {
            Text("No se encontraron artículos")
            Text("Cambia la pestaña, la búsqueda o el filtro.", color = Color.Gray)
        } else {
            filteredArticles.forEach { article ->
                ArticleItem(article = article)
                Spacer(modifier = Modifier.height(24.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(Color(0xFFEEEEEE))
                )
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FeedScreenPreview() {
    FeedScreen()
}