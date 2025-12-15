package com.example.project3371.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.project3371.data.AuthStore
import com.example.project3371.data.Role
import com.example.project3371.data.User
import com.example.project3371.databinding.ActivityRegisterBinding
import com.example.project3371.util.AudioPlayer

class RegisterActivity : AppCompatActivity() {

    private lateinit var b: ActivityRegisterBinding
    private lateinit var auth: AuthStore
    private lateinit var audio: AudioPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(b.root)

        auth = AuthStore(this)
        audio = AudioPlayer()

        val roleAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            listOf("PARENT", "KID")
        )
        b.spRole.adapter = roleAdapter

        val parentNames = auth.getParents().map { it.username }
        val parentAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, parentNames)
        b.spParent.adapter = parentAdapter

        b.btnRegister.setOnClickListener {
            audio.playClick()
            val username = b.etUsername.text.toString().trim()
            val pass = b.etPassword.text.toString()
            if (username.isBlank() || pass.length < 4) {
                showMsg("Invalid", "Enter a username and a password (min 4 chars).")
                return@setOnClickListener
            }

            val role = Role.valueOf(b.spRole.selectedItem.toString())
            val linkedParent = if (role == Role.KID) {
                if (parentNames.isEmpty()) {
                    showMsg("No parents found", "Create a parent account first.")
                    return@setOnClickListener
                }
                b.spParent.selectedItem.toString()
            } else null

            val ok = auth.register(
                User(
                    username = username,
                    passwordHash = auth.hashPassword(pass),
                    role = role,
                    linkedParent = linkedParent
                )
            )

            if (!ok) {
                showMsg("Taken", "That username already exists.")
                return@setOnClickListener
            }

            showMsg("Success", "Account created! Please login.") { finish() }
        }

        b.btnBack.setOnClickListener { finish() }
    }

    private fun showMsg(title: String, msg: String, onOk: (() -> Unit)? = null) {
        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(msg)
            .setPositiveButton("OK") { _, _ -> onOk?.invoke() }
            .show()
    }
}
