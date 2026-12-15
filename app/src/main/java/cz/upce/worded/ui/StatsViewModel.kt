package cz.upce.worded.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.map
import cz.upce.worded.data.Game
import cz.upce.worded.data.GameDatabase
import cz.upce.worded.data.GameRepository

data class Stats(
    val played: Int,
    val wins: Int,
    val winPercent: Int,
    val averageAttempts: Double?
)

class StatsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = GameRepository(
        GameDatabase.getInstance(application).gameDao()
    )

    val games: LiveData<List<Game>> = repository.games.asLiveData()

    val stats: LiveData<Stats> = games.map { list ->
        val wonGames = list.filter { it.won }
        Stats(
            played = list.size,
            wins = wonGames.size,
            winPercent = if (list.isEmpty()) 0 else wonGames.size * 100 / list.size,
            averageAttempts = if (wonGames.isEmpty()) null else wonGames.map { it.attempts }.average()
        )
    }
}
