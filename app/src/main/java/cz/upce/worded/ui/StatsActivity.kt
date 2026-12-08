package cz.upce.worded.ui

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import cz.upce.worded.R
import cz.upce.worded.databinding.ActivityStatsBinding

// Obrazovka se statistikami a historií odehraných her
class StatsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStatsBinding
    private val viewModel: StatsViewModel by viewModels()
    private val adapter = HistoryAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStatsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerGames.layoutManager = LinearLayoutManager(this)
        binding.recyclerGames.adapter = adapter

        // Seznam her
        viewModel.games.observe(this) { games ->
            adapter.setGames(games)
            binding.textEmpty.visibility = if (games.isEmpty()) View.VISIBLE else View.GONE
        }

        // Souhrnné statistiky
        viewModel.stats.observe(this) { stats ->
            binding.textPlayed.text = getString(R.string.stats_played, stats.played)
            binding.textWins.text = getString(R.string.stats_wins, stats.wins, stats.winPercent)
            binding.textAverage.text = if (stats.averageAttempts == null) {
                getString(R.string.stats_average_none)
            } else {
                getString(R.string.stats_average, stats.averageAttempts)
            }
        }

        binding.buttonBack.setOnClickListener { finish() }
    }
}
