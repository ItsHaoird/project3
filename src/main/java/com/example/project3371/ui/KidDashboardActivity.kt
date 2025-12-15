package com.example.project3371.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.project3371.data.AuthStore
import com.example.project3371.databinding.ActivityKidDashboardBinding
import com.example.project3371.util.AudioPlayer

class KidDashboardActivity : AppCompatActivity() {

    private lateinit var b: ActivityKidDashboardBinding
    private lateinit var auth: AuthStore
    private lateinit var audio: AudioPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityKidDashboardBinding.inflate(layoutInflater)
        setContentView(b.root)

        auth = AuthStore(this)
        audio = AudioPlayer()

        val u = auth.getCurrentUser()
        b.tvWelcome.text = "Hi, ${u?.username ?: "Kid"}!"

        b.btnPlay.setOnClickListener {
            audio.playClick()
            startActivity(Intent(this, LevelSelectActivity::class.java))
        }

        b.btnLogout.setOnClickListener {
            audio.playClick()
            AlertDialog.Builder(this)
                .setTitle("Logout?")
                .setMessage("Do you want to logout?")
                .setPositiveButton("Yes") { _, _ ->
                    auth.logout()
                    startActivity(Intent(this, LoginActivity::class.java))
                    finish()
                }
                .setNegativeButton("No", null)
                .show()
        }
    }
}
