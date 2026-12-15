package cz.upce.worded.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "games")
data class Game(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val word: String,
    val attempts: Int,
    val won: Boolean,
    val playedAt: Long
)
