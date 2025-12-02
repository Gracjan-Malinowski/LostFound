package com.example.lostfound.model

data class Post(
    var id: String = "",
    val type: String = "LOST",
    val title: String = "",
    val description: String = "",
    val category: String = "OTHER",
    val userId: String = "",
    val timestamp: Long = System.currentTimeMillis()
) {

    constructor() : this("", "", "", "", "", "",  0)
}