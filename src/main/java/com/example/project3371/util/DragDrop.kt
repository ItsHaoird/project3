package com.example.project3371.util

import android.content.ClipData
import android.view.DragEvent
import android.view.View
import android.widget.LinearLayout
import com.google.android.material.chip.Chip

object DragDrop {

    fun makeDraggable(chip: Chip) {
        chip.setOnLongClickListener { v ->
            val data = ClipData.newPlainText("cmd", chip.text.toString())
            v.startDragAndDrop(data, View.DragShadowBuilder(v), null, 0)
            true
        }
    }

    fun installDropZone(dropZone: LinearLayout, onAdded: (String) -> Unit) {
        dropZone.setOnDragListener { _, event ->
            when (event.action) {
                DragEvent.ACTION_DRAG_STARTED -> true
                DragEvent.ACTION_DROP -> {
                    val txt = event.clipData.getItemAt(0).text.toString()
                    onAdded(txt)
                    true
                }
                else -> true
            }
        }
    }
}
