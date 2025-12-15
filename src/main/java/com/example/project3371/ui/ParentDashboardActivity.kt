package com.example.project3371.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.project3371.data.AuthStore
import com.example.project3371.databinding.ActivityParentDashboardBinding
import com.example.project3371.util.AudioPlayer

class ParentDashboardActivity : AppCompatActivity() {

    private lateinit var b: ActivityParentDashboardBinding
    private lateinit var auth: AuthStore
    private lateinit var audio: AudioPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ViewBinding
        b = ActivityParentDashboardBinding.inflate(layoutInflater)
        setContentView(b.root)

        auth = AuthStore(this)
        audio = AudioPlayer()

        val parent = auth.getCurrentUser()
        b.tvWelcome.text = "Parent: ${parent?.username ?: ""}"

        val kids = auth.getKidsOfParent(parent?.username ?: "")
        b.tvKids.text = if (kids.isEmpty()) {
            "No linked kids yet."
        } else {
            "Kids:\n" + kids.joinToString("\n") { "• ${it.username}" }
        }

        b.btnViewReport.setOnClickListener {
            audio.playClick()
            if (kids.isEmpty()) {
                AlertDialog.Builder(this)
                    .setTitle("No kids")
                    .setMessage("Create a kid account linked to this parent first.")
                    .setPositiveButton("OK", null)
                    .show()
            } else {
                val intent = Intent(this, ParentReportActivity::class.java)
                intent.putExtra("kidUsername", kids.first().username)
                startActivity(intent)
            }
        }

        b.btnLogout.setOnClickListener {
            audio.playClick()
            auth.logout()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
