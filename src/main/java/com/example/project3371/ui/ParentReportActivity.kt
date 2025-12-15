package com.example.project3371.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.project3371.data.AuthStore
import com.example.project3371.data.ProgressRepository
import com.example.project3371.databinding.ActivityParentReportBinding
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry

class ParentReportActivity : AppCompatActivity() {

    private lateinit var b: ActivityParentReportBinding
    private lateinit var auth: AuthStore
    private lateinit var repo: ProgressRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityParentReportBinding.inflate(layoutInflater)
        setContentView(b.root)

        auth = AuthStore(this)
        repo = ProgressRepository(this)

        val parent = auth.getCurrentUser()
        val kidUsername = intent.getStringExtra("kidUsername") ?: ""

        // Security rule: kid data visible only to their parent
        val kids = auth.getKidsOfParent(parent?.username ?: "")
        if (kids.none { it.username == kidUsername }) {
            b.tvTitle.text = "Access denied"
            b.tvHistory.text = "You can only view reports for your linked kids."
            return
        }

        b.tvTitle.text = "Report: $kidUsername"

        val results = repo.getResultsForUser(kidUsername)
        if (results.isEmpty()) {
            b.tvHistory.text = "No history yet."
            return
        }

        b.tvHistory.text = results.sortedByDescending { it.timestamp }.joinToString("\n") {
            "L${it.level} G${it.gameId} | attempts=${it.attempts} | success=${it.success}"
        }

        // Chart: wins per game (1..3 easy + 1..3 hard mapped to 1..6 keys)
        val wins = IntArray(7)
        val attempts = IntArray(7)

        results.forEach {
            val key = if (it.level == 1) it.gameId else 3 + it.gameId
            attempts[key]++
            if (it.success) wins[key]++
        }

        val entries = mutableListOf<BarEntry>()
        for (g in 1..6) entries.add(BarEntry(g.toFloat(), wins[g].toFloat()))

        val set = BarDataSet(entries, "Wins per Game (1-6)")
        val data = BarData(set)
        b.chart.data = data
        b.chart.description.isEnabled = false
        b.chart.invalidate()
    }
}
