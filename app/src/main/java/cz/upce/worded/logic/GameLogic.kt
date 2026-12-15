package cz.upce.worded.logic

const val WORD_LENGTH = 5
const val MAX_ATTEMPTS = 6

enum class LetterState { EMPTY, ABSENT, PRESENT, CORRECT }

enum class GameStatus { PLAYING, WON, LOST }

data class Tile(val letter: String, val state: LetterState)

fun evaluate(secret: String, guess: String): List<LetterState> {
    val result = MutableList(guess.length) { LetterState.ABSENT }
    val remaining = secret.toMutableList()

    for (i in guess.indices) {
        if (guess[i] == secret[i]) {
            result[i] = LetterState.CORRECT
            remaining[i] = ' '
        }
    }

    for (i in guess.indices) {
        if (result[i] == LetterState.CORRECT) continue
        val index = remaining.indexOf(guess[i])
        if (index != -1) {
            result[i] = LetterState.PRESENT
            remaining[index] = ' '
        }
    }
    return result
}
