package com.arakanmedia.tv.data

data class Channel(
    val id: String,
    val name: String,
    val url: String,
    val logoUrl: String? = null,
    val group: String = "Movies",
    val userAgent: String? = null,
    val referrer: String? = null
)
