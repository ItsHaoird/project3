package com.example.project3371.data

import android.content.Context
import org.json.JSONObject

class ProgressRepository(ctx: Context) {
    private val logger = ProgressLogger(ctx)

    fun log(result: GameResult) = logger.append(result)

    fun getResultsForUser(username: String): List<GameResult> =
        logger.readAllLines().mapNotNull { parse(it) }.filter { it.username == username }

    fun getResultsForParent(parent: String, kids: List<User>): List<GameResult> {
        val kidSet = kids.map { it.username }.toSet()
        return logger.readAllLines().mapNotNull { parse(it) }.filter { it.username in kidSet }
    }

    private fun parse(line: String): GameResult? = try {
        val o = JSONObject(line)
        GameResult(
            username = o.getString("username"),
            role = Role.valueOf(o.getString("role")),
            level = o.getInt("level"),
            gameId = o.getInt("gameId"),
            attempts = o.getInt("attempts"),
            success = o.getBoolean("success"),
            timestamp = o.getLong("timestamp")
        )
    } catch (_: Exception) { null }
}
