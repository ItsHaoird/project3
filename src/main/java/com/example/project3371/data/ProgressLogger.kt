package com.example.project3371.data

import android.content.Context
import java.io.File

class ProgressLogger(private val ctx: Context) {
    private val file: File = File(ctx.filesDir, "progress_log.jsonl")

    fun append(result: GameResult) {
        val line = buildString {
            append("{")
            append("\"username\":\"${result.username}\",")
            append("\"role\":\"${result.role.name}\",")
            append("\"level\":${result.level},")
            append("\"gameId\":${result.gameId},")
            append("\"attempts\":${result.attempts},")
            append("\"success\":${result.success},")
            append("\"timestamp\":${result.timestamp}")
            append("}")
        }
        file.appendText(line + "\n")
    }

    fun readAllLines(): List<String> {
        if (!file.exists()) return emptyList()
        return file.readLines()
    }
}
