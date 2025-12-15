package com.example.project3371.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.project3371.databinding.ActivityLevelSelectBinding
import com.example.project3371.util.AudioPlayer

class LevelSelectActivity : AppCompatActivity() {

    private lateinit var b: ActivityLevelSelectBinding
    private lateinit var audio: AudioPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityLevelSelectBinding.inflate(layoutInflater)
        setContentView(b.root)

        audio = AudioPlayer()

        b.btnLevel1.setOnClickListener { openLevel(1) }
        b.btnLevel2.setOnClickListener { openLevel(2) }
        b.btnBack.setOnClickListener { finish() }
    }

    private fun openLevel(level: Int) {
        audio.playClick()
        val i = Intent(this, GameHostActivity::class.java)
        i.putExtra("level", level)
        i.putExtra("gameId", 1) // start at game 1 for that level
        startActivity(i)
    }
}
