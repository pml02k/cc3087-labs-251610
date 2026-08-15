package com.estefanie.techfeed.model

data class Article(
    val author: String,
    val title: String,
    val excerpt: String,
    val readTimeMinutes: Int,
    val date: String,
    val avatarColor: Long,
    val thumbnailColor: Long,
    val isAuthorFollowed: Boolean,
    val isFeatured: Boolean
)