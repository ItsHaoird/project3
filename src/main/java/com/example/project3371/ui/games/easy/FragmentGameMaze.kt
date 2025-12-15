package com.example.project3371.ui.games.easy

import android.os.Bundle
import android.view.DragEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.project3371.databinding.FragmentGameMazeBinding

class FragmentGameMaze : Fragment() {

    private var _b: FragmentGameMazeBinding? = null
    private val b get() = _b!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _b = FragmentGameMazeBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        b.cmdUp.setOnLongClickListener {
            it.startDragAndDrop(null, View.DragShadowBuilder(it), it, 0)
            true
        }

        b.dropZone.setOnDragListener { _, event ->
            if (event.action == DragEvent.ACTION_DROP) {
                b.tvInstruction.text = "Success!"
            }
            true
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}
