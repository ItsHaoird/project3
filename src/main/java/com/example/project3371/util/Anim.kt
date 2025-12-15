package com.example.project3371.util

import android.animation.ObjectAnimator
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator

object Anim {
    fun bounce(v: View) {
        ObjectAnimator.ofFloat(v, View.SCALE_X, 1f, 1.1f, 1f).apply {
            duration = 300
            interpolator = AccelerateDecelerateInterpolator()
            start()
        }
        ObjectAnimator.ofFloat(v, View.SCALE_Y, 1f, 1.1f, 1f).apply {
            duration = 300
            interpolator = AccelerateDecelerateInterpolator()
            start()
        }
    }

    fun slideIn(v: View) {
        v.translationY = 80f
        v.alpha = 0f
        v.animate().translationY(0f).alpha(1f).setDuration(350).start()
    }
}
