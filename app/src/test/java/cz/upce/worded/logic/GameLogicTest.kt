package cz.upce.worded.logic

import cz.upce.worded.logic.LetterState.ABSENT
import cz.upce.worded.logic.LetterState.CORRECT
import cz.upce.worded.logic.LetterState.PRESENT
import org.junit.Assert.assertEquals
import org.junit.Test

class GameLogicTest {

    @Test
    fun allCorrect() {
        assertEquals(List(5) { CORRECT }, evaluate("crane", "crane"))
    }

    @Test
    fun allAbsent() {
        assertEquals(List(5) { ABSENT }, evaluate("crane", "toils"))
    }

    @Test
    fun allPresent() {
        // všechna písmena ve slově jsou, ale každé na jiném místě
        assertEquals(List(5) { PRESENT }, evaluate("abcde", "bcdea"))
    }

    @Test
    fun mixed() {
        assertEquals(
            listOf(CORRECT, PRESENT, PRESENT, ABSENT, ABSENT),
            evaluate("crane", "cents")
        )
    }

    @Test
    fun duplicateLetterInGuessCountedOnlyOnce() {
        // "speed" má dvě E, v "abide" je jen jedno -> žlutě se obarví jen jedno
        assertEquals(
            listOf(ABSENT, ABSENT, PRESENT, ABSENT, PRESENT),
            evaluate("abide", "speed")
        )
    }

    @Test
    fun correctLetterHasPriorityOverPresent() {
        // "eagle" má dvě E a obě sedí na místě, prostřední E z "eerie" už je navíc
        assertEquals(
            listOf(CORRECT, ABSENT, ABSENT, ABSENT, CORRECT),
            evaluate("eagle", "eerie")
        )
    }
}
