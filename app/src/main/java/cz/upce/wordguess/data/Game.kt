package cz.upce.wordguess.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// Jedna odehraná hra = jeden řádek v tabulce "games"
@Entity(tableName = "games")
data class Game(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val word: String,      // tajné slovo
    val attempts: Int,     // kolik tipů bylo potřeba
    val won: Boolean,      // true = uhodnuto, false = prohra
    val playedAt: Long     // čas konce hry (milisekundy)
)
