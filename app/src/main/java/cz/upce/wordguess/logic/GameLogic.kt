package cz.upce.wordguess.logic

const val WORD_LENGTH = 5   // délka slova
const val MAX_ATTEMPTS = 6  // počet pokusů

// Stav jednoho písmene v mřížce
enum class LetterState { EMPTY, ABSENT, PRESENT, CORRECT }

// Stav celé hry
enum class GameStatus { PLAYING, WON, LOST }

// Jedno políčko mřížky: písmeno + jeho barva
data class Tile(val letter: String, val state: LetterState)

// Vyhodnotí tip proti tajnému slovu:
// CORRECT = správné písmeno na správném místě (zelená)
// PRESENT = písmeno ve slově je, ale jinde (žlutá)
// ABSENT  = písmeno ve slově není (šedá)
fun evaluate(secret: String, guess: String): List<LetterState> {
    val result = MutableList(guess.length) { LetterState.ABSENT }
    // písmena tajného slova, která ještě nebyla "spotřebována" jiným písmenem tipu
    val remaining = secret.toMutableList()

    // 1. průchod: zelená (stejné písmeno na stejném místě)
    for (i in guess.indices) {
        if (guess[i] == secret[i]) {
            result[i] = LetterState.CORRECT
            remaining[i] = ' '
        }
    }

    // 2. průchod: žlutá (písmeno je ve slově jinde a ještě není spotřebované)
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
