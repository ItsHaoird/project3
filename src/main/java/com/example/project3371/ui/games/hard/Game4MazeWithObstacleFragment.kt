package com.example.project3371.ui.games.hard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import com.example.project3371.databinding.FragmentGameMazeBinding
import com.example.project3371.ui.games.BaseGameFragment
import com.example.project3371.util.Anim
import com.example.project3371.util.DragDrop
import com.google.android.material.chip.Chip

class Game4MazeWithObstacleFragment : BaseGameFragment() {

    private var _b: FragmentGameMazeBinding? = null
    private val b get() = _b!!

    private val commands = mutableListOf<String>()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _b = FragmentGameMazeBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        setupPalette()
        DragDrop.installDropZone(b.dropZone) { cmd ->
            commands.add(cmd)
            val c = Chip(requireContext()); c.text = cmd
            b.dropZone.addView(c); Anim.bounce(c)
        }

        resetRobot()

        b.btnStart.setOnClickListener {
            audio.playClick()
            attempts++
            runHardMaze()
        }

        b.btnRetry.setOnClickListener {
            audio.playClick()
            commands.clear()
            b.dropZone.removeAllViews()
            resetRobot()
        }
    }

    private fun setupPalette() {
        makeCmd(b.cmdUp, "UP")
        makeCmd(b.cmdDown, "DOWN")
        makeCmd(b.cmdRight, "RIGHT")
    }

    private fun makeCmd(chip: Chip, label: String) {
        chip.text = label
        DragDrop.makeDraggable(chip)
    }

    private fun resetRobot() {
        b.robot.translationX = 0f
        b.robot.translationY = 0f
        Anim.slideIn(b.robot)
    }

    private fun runHardMaze() {
        // 4x3 grid; more walls.
        val walls = setOf(1 to 0, 2 to 1, 1 to 2)
        val goal = 3 to 2
        var cx = 0
        var cy = 0

        fun blocked(nx: Int, ny: Int): Boolean {
            if (nx !in 0..3 || ny !in 0..2) return true
            return (nx to ny) in walls
        }

        for (cmd in commands) {
            val (nx, ny) = when (cmd) {
                "UP" -> cx to (cy - 1)
                "DOWN" -> cx to (cy + 1)
                "RIGHT" -> (cx + 1) to cy
                "LEFT" -> (cx - 1) to cy
                else -> cx to cy
            }
            if (!blocked(nx, ny)) {
                cx = nx; cy = ny
            }
        }

        val tileSize = 120f
        b.robot.animate()
            .translationX(cx * tileSize)
            .translationY(cy * tileSize)
            .setDuration(450)
            .withEndAction {
                recordAndShow(cx == goal.first && cy == goal.second)
            }
            .start()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}
