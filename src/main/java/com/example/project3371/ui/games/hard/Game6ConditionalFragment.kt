package com.example.project3371.ui.games.hard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.project3371.databinding.FragmentGame6ConditionalBinding

class Game6ConditionalFragment : Fragment() {

    private var _b: FragmentGame6ConditionalBinding? = null
    private val b get() = _b!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _b = FragmentGame6ConditionalBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        b.cmdIf.setOnLongClickListener {
            it.startDragAndDrop(null, View.DragShadowBuilder(it), it, 0)
            true
        }

        b.cmdMove.setOnLongClickListener {
            it.startDragAndDrop(null, View.DragShadowBuilder(it), it, 0)
            true
        }

        b.cmdTurn.setOnLongClickListener {
            it.startDragAndDrop(null, View.DragShadowBuilder(it), it, 0)
            true
        }

        b.dropZone.setOnDragListener { _, event ->
            if (event.action == android.view.DragEvent.ACTION_DROP) {
                b.tvHint.text = "Condition applied!"
            }
            true
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}
