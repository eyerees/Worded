package cz.upce.worded.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface GameDao {

    @Query("SELECT * FROM games ORDER BY playedAt DESC")
    fun getAll(): Flow<List<Game>>

    @Insert
    suspend fun insert(game: Game)
}
