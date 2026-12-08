package cz.upce.worded.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.map
import cz.upce.worded.data.Game
import cz.upce.worded.data.GameDatabase
import cz.upce.worded.data.GameRepository

// Souhrnné statistiky vypočítané ze všech odehraných her
data class Stats(
    val played: Int,           // kolik her bylo odehráno
    val wins: Int,             // kolik z nich skončilo výhrou
    val winPercent: Int,       // procento výher
    val averageAttempts: Double? // průměr pokusů u vyhraných her (null = žádná výhra)
)

class StatsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = GameRepository(
        GameDatabase.getInstance(application).gameDao()
    )

    // Všechny hry z databáze, nejnovější první (Flow převedený na LiveData)
    val games: LiveData<List<Game>> = repository.games.asLiveData()

    // Statistiky se přepočítají vždy, když se změní seznam her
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
