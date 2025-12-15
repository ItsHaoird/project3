package com.example.project3371.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.project3371.databinding.ActivityGameHostBinding
import com.example.project3371.ui.games.easy.FragmentGameMaze
import com.example.project3371.ui.games.easy.GameSequenceFragment
import com.example.project3371.ui.games.hard.Game4MazeWithObstacleFragment
import com.example.project3371.ui.games.hard.Game5LoopPatternFragment
import com.example.project3371.ui.games.hard.Game6ConditionalFragment
import com.example.project3371.ui.games.easy.Game3MatchCOmmandsFragments



class GameHostActivity : AppCompatActivity() {

    private lateinit var b: ActivityGameHostBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        b = ActivityGameHostBinding.inflate(layoutInflater)
        setContentView(b.root)

        val level = intent.getIntExtra("level", 1)
        val gameId = intent.getIntExtra("gameId", 1)

        b.tvTitle.text = "Level $level - Game $gameId"


        val fragment = when (level to gameId) {
            1 to 1 -> FragmentGameMaze()
            1 to 2 -> GameSequenceFragment()
            1 to 3 -> Game3MatchCOmmandsFragments()
            2 to 1 -> Game4MazeWithObstacleFragment()
            2 to 2 -> Game5LoopPatternFragment()
            2 to 3 -> Game6ConditionalFragment()
            else -> FragmentGameMaze()
        }

        fragment.arguments = Bundle().apply {
            putInt("level", level)
            putInt("gameId", gameId)
        }

        supportFragmentManager.beginTransaction()
            .replace(b.fragmentContainer.id, fragment)
            .commit()

        b.btnExit.setOnClickListener {
            startActivity(Intent(this, KidDashboardActivity::class.java))
            finish()
        }
    }
}
