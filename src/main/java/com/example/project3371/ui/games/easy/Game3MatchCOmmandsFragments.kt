package com.example.project3371.ui.games.easy

import android.os.Bundle
import android.view.DragEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.project3371.databinding.FragmentGameMatchBinding

class Game3MatchCOmmandsFragments : Fragment() {

    private var _b: FragmentGameMatchBinding? = null
    private val b get() = _b!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _b = FragmentGameMatchBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        fun startDrag(v: View): Boolean {
            v.startDragAndDrop(null, View.DragShadowBuilder(v), v, 0)
            return true
        }

        b.cmdMove.setOnLongClickListener { startDrag(it) }
        b.cmdTurn.setOnLongClickListener { startDrag(it) }
        b.cmdJump.setOnLongClickListener { startDrag(it) }

        b.dropZone.setOnDragListener { _, event ->
            if (event.action == DragEvent.ACTION_DROP) {
                val dragged = event.localState as? View
                val label = (dragged as? android.widget.TextView)?.text?.toString() ?: ""
                b.tvHint.text = if (label == "MOVE") "Success!" else "Try again"
            }
            true
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}
