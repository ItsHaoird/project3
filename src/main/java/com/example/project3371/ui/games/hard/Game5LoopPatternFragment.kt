package com.example.project3371.ui.games.hard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.project3371.databinding.FragmentGameLoopBinding
import com.example.project3371.ui.games.BaseGameFragment
import com.example.project3371.util.DragDrop
import com.google.android.material.chip.Chip

class Game5LoopPatternFragment : BaseGameFragment() {

    private var _b: FragmentGameLoopBinding? = null
    private val b get() = _b!!
    private val picked = mutableListOf<String>()

    // Simple “loop” concept: must include LOOP + RIGHT + DOWN (≥3 commands)
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _b = FragmentGameLoopBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        b.tvHint.text = "Build a plan using LOOP + RIGHT + DOWN"

        listOf(b.cmdLoop, b.cmdRight, b.cmdDown, b.cmdUp).forEach { DragDrop.makeDraggable(it) }

        DragDrop.installDropZone(b.dropZone) { cmd ->
            picked.add(cmd)
            val c = Chip(requireContext()); c.text = cmd
            b.dropZone.addView(c)
        }

        b.btnStart.setOnClickListener {
            audio.playClick()
            attempts++
            val success = picked.contains("LOOP") && picked.contains("RIGHT") && picked.contains("DOWN")
            recordAndShow(success)
        }

        b.btnRetry.setOnClickListener {
            audio.playClick()
            picked.clear()
            b.dropZone.removeAllViews()
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
