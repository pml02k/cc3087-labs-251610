package com.estefanie.techfeed.data

import com.estefanie.techfeed.model.Article

object ArticleData {
    val articles = listOf(
        Article(
            author = "Carlos Dev",
            title = "El futuro de Kotlin Multiplatform",
            excerpt = "Por qué KMP está cambiando las reglas del juego en el desarrollo móvil moderno.",
            readTimeMinutes = 6,
            date = "10 ago",
            avatarColor = 0xFFF29C38,
            thumbnailColor = 0xFFE5D5BA,
            isAuthorFollowed = true,
            isFeatured = false
        ),
        Article(
            author = "Laura Sys",
            title = "Arquitecturas limpias en Android",
            excerpt = "Una guía rápida para no perderte entre tantas capas de abstracción y no morir en el intento.",
            readTimeMinutes = 8,
            date = "5 ago",
            avatarColor = 0xFF5C9ECA,
            thumbnailColor = 0xFFC5D1B7,
            isAuthorFollowed = false,
            isFeatured = true
        ),
        Article(
            author = "Kevin Tech",
            title = "Optimizando consultas SQL",
            excerpt = "Pequeños cambios en tus queries que reducen el tiempo de respuesta drásticamente en producción.",
            readTimeMinutes = 4,
            date = "1 ago",
            avatarColor = 0xFFC084B6,
            thumbnailColor = 0xFFDFBA92,
            isAuthorFollowed = true,
            isFeatured = true
        )
    )
}