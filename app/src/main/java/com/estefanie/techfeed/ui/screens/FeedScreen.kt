package com.estefanie.techfeed.ui.screens

/*
* RESPUESTAS RUTA B:
* 1. Al quitar el weight(1f), la columna intenta ocupar todo el ancho natural de sus textos. Si el título o extracto son muy largos, empujarán la miniatura fuera de la pantalla. El weight obliga a la columna a usar solo el espacio que sobra, respetando los 80dp fijos de la miniatura.
* 2. Recibir un Modifier por parámetro permite reutilizar el componente. Si el componente fijara su propio padding internamente, no podríamos adaptarlo si otra pantalla requiere que el artículo esté más pegado a los bordes o tenga un color de fondo distinto desde afuera.
*/

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.estefanie.techfeed.data.ArticleData
import com.estefanie.techfeed.ui.components.ArticleItem
import com.estefanie.techfeed.ui.components.TabsRow
import com.estefanie.techfeed.ui.components.TopBar

@Composable
fun FeedScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        TopBar()

        Spacer(modifier = Modifier.height(24.dp))
        TabsRow()

        Spacer(modifier = Modifier.height(16.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(Color.LightGray)
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Aquí la pantalla recorre la lista tipada, cumpliendo con la rúbrica
        ArticleData.articles.forEach { article ->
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

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FeedScreenPreview() {
    FeedScreen()
}