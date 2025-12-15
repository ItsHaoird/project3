package com.example.project3371.data

enum class Role { PARENT, KID }

data class User(
    val username: String,
    val passwordHash: String,
    val role: Role,
    val linkedParent: String? = null // only for kids
)

data class GameResult(
    val username: String,
    val role: Role,
    val level: Int,
    val gameId: Int,
    val attempts: Int,
    val success: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)
