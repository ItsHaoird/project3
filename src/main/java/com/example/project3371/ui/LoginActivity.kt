package com.example.project3371.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.project3371.data.AuthStore
import com.example.project3371.data.Role
import com.example.project3371.databinding.ActivityLoginBinding
import com.example.project3371.util.Anim
import com.example.project3371.util.AudioPlayer

class LoginActivity : AppCompatActivity() {

    private lateinit var b: ActivityLoginBinding
    private lateinit var auth: AuthStore
    private lateinit var audio: AudioPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        b = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(b.root)

        auth = AuthStore(this)
        audio = AudioPlayer()

        Anim.slideIn(b.cardLogin)

        b.btnLogin.setOnClickListener {
            audio.playClick()

            val username = b.etUsername.text.toString().trim()
            val password = b.etPassword.text.toString()

            val user = auth.login(username, password)
            if (user == null) {
                AlertDialog.Builder(this)
                    .setTitle("Login failed")
                    .setMessage("Incorrect username or password.")
                    .setPositiveButton("OK", null)
                    .show()
                return@setOnClickListener
            }

            val next = when (user.role) {
                Role.PARENT -> ParentDashboardActivity::class.java
                Role.KID -> KidDashboardActivity::class.java
            }

            startActivity(Intent(this, next))
            finish()
        }

        b.btnCreate.setOnClickListener {
            audio.playClick()
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}
