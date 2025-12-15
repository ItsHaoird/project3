package com.example.project3371.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.security.MessageDigest

class AuthStore(private val ctx: Context) {

    private val prefs = ctx.getSharedPreferences("auth_store", Context.MODE_PRIVATE)

    fun hashPassword(raw: String): String {
        val md = MessageDigest.getInstance("SHA-256")
        val bytes = md.digest(raw.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }

    fun register(user: User): Boolean {
        val users = loadUsers().toMutableList()
        if (users.any { it.username.equals(user.username, true) }) return false
        users.add(user)
        saveUsers(users)
        return true
    }

    fun login(username: String, rawPassword: String): User? {
        val users = loadUsers()
        val found = users.firstOrNull { it.username.equals(username, true) } ?: return null
        if (found.passwordHash != hashPassword(rawPassword)) return null
        setCurrentUser(found.username)
        return found
    }

    fun logout() { prefs.edit().remove("current_user").apply() }

    fun getCurrentUser(): User? {
        val u = prefs.getString("current_user", null) ?: return null
        return loadUsers().firstOrNull { it.username == u }
    }

    fun getParents(): List<User> = loadUsers().filter { it.role == Role.PARENT }
    fun getKidsOfParent(parentUsername: String): List<User> =
        loadUsers().filter { it.role == Role.KID && it.linkedParent == parentUsername }

    private fun setCurrentUser(username: String) {
        prefs.edit().putString("current_user", username).apply()
    }

    private fun loadUsers(): List<User> {
        val raw = prefs.getString("users_json", "[]") ?: "[]"
        val arr = JSONArray(raw)
        val out = mutableListOf<User>()
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            out.add(
                User(
                    username = o.getString("username"),
                    passwordHash = o.getString("passwordHash"),
                    role = Role.valueOf(o.getString("role")),
                    linkedParent = if (o.has("linkedParent")) o.optString("linkedParent", null) else null
                )
            )
        }
        return out
    }

    private fun saveUsers(users: List<User>) {
        val arr = JSONArray()
        users.forEach {
            val o = JSONObject()
            o.put("username", it.username)
            o.put("passwordHash", it.passwordHash)
            o.put("role", it.role.name)
            if (it.linkedParent != null) o.put("linkedParent", it.linkedParent)
            arr.put(o)
        }
        prefs.edit().putString("users_json", arr.toString()).apply()
    }
}
