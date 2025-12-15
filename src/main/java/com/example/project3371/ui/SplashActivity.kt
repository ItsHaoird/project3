package com.example.project3371.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.project3371.data.AuthStore
import com.example.project3371.data.Role

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val auth = AuthStore(this)
        val u = auth.getCurrentUser()

        val next = if (u == null) {
            Intent(this, LoginActivity::class.java)
        } else {
            when (u.role) {
                Role.PARENT -> Intent(this, ParentDashboardActivity::class.java)
                Role.KID -> Intent(this, KidDashboardActivity::class.java)
            }
        }
        startActivity(next)
        finish()
    }
}
