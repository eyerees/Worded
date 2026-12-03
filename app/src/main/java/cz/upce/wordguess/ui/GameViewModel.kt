package cz.upce.wordguess.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import cz.upce.wordguess.data.Game
import cz.upce.wordguess.data.GameDatabase
import cz.upce.wordguess.data.GameRepository
import cz.upce.wordguess.data.WordList
import cz.upce.wordguess.logic.GameStatus
import cz.upce.wordguess.logic.LetterState
import cz.upce.wordguess.logic.MAX_ATTEMPTS
import cz.upce.wordguess.logic.Tile
import cz.upce.wordguess.logic.WORD_LENGTH
import cz.upce.wordguess.logic.evaluate
import kotlinx.coroutines.launch

// ViewModel drží rozehranou hru. Přežije otočení displeje, takže se hra nezačne znovu.
class GameViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = GameRepository(
        GameDatabase.getInstance(application).gameDao()
    )
    private val words = WordList.load(application)
    // Povolené tipy: velký slovník + všechna možná tajná slova
    private val validWords = WordList.loadValid(application) + words

    private var secret = words.random()
    private val guesses = mutableListOf<String>()

    private val _board = MutableLiveData<List<Tile>>()
    val board: LiveData<List<Tile>> = _board

    private val _status = MutableLiveData(GameStatus.PLAYING)
    val status: LiveData<GameStatus> = _status

    // Tajné slovo (zobrazíme ho při prohře)
    val answer: String get() = secret

    init {
        updateBoard()
    }

    // Vrátí true, pokud byl tip přijat
    fun submitGuess(input: String): Boolean {
        val guess = input.trim().lowercase()
        val valid = guess.length == WORD_LENGTH && guess in validWords
        if (_status.value != GameStatus.PLAYING || !valid) return false

        guesses.add(guess)
        updateBoard()

        if (guess == secret) {
            finishGame(GameStatus.WON)
        } else if (guesses.size == MAX_ATTEMPTS) {
            finishGame(GameStatus.LOST)
        }
        return true
    }

    fun newGame() {
        secret = words.random()
        guesses.clear()
        _status.value = GameStatus.PLAYING
        updateBoard()
    }

    private fun finishGame(result: GameStatus) {
        _status.value = result
        // Výsledek uložíme do databáze
        viewModelScope.launch {
            repository.insert(
                Game(
                    word = secret,
                    attempts = guesses.size,
                    won = result == GameStatus.WON,
                    playedAt = System.currentTimeMillis()
                )
            )
        }
    }

    // Sestaví mřížku 6 x 5: odehrané řádky s barvami, zbytek prázdný
    private fun updateBoard() {
        val tiles = mutableListOf<Tile>()
        for (row in 0 until MAX_ATTEMPTS) {
            if (row < guesses.size) {
                val guess = guesses[row]
                val states = evaluate(secret, guess)
                for (i in 0 until WORD_LENGTH) {
                    tiles.add(Tile(guess[i].uppercase(), states[i]))
                }
            } else {
                repeat(WORD_LENGTH) { tiles.add(Tile("", LetterState.EMPTY)) }
            }
        }
        _board.value = tiles
    }
}
