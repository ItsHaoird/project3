package com.example.project3371.ui.games

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.example.project3371.data.AuthStore
import com.example.project3371.data.GameResult
import com.example.project3371.data.ProgressRepository
import com.example.project3371.util.AudioPlayer

abstract class BaseGameFragment : Fragment() {

    protected lateinit var auth: AuthStore
    protected lateinit var repo: ProgressRepository
    protected val audio = AudioPlayer()

    protected var attempts: Int = 0
    protected val level: Int by lazy { requireArguments().getInt("level") }
    protected val gameId: Int by lazy { requireArguments().getInt("gameId") }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        auth = AuthStore(requireContext())
        repo = ProgressRepository(requireContext())
    }

    override fun onDestroy() {
        super.onDestroy()
        audio.release()
    }

    protected fun recordAndShow(success: Boolean) {
        val u = auth.getCurrentUser() ?: return
        repo.log(
            GameResult(
                username = u.username,
                role = u.role,
                level = level,
                gameId = gameId,
                attempts = attempts,
                success = success
            )
        )

        if (success) audio.playSuccess() else audio.playFail()

        AlertDialog.Builder(requireContext())
            .setTitle(if (success) "Great job!" else "Try again!")
            .setMessage(
                if (success) "You solved it in $attempts attempt(s)!"
                else "Not quite. Tap Retry and adjust your commands."
            )
            .setPositiveButton(if (success) "OK" else "Retry", null)
            .show()
    }
}


