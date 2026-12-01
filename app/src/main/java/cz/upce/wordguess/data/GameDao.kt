package cz.upce.wordguess.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

// DAO = metody pro práci s tabulkou
@Dao
interface GameDao {

    // Nejnovější hry nahoře (využijeme později pro statistiky)
    @Query("SELECT * FROM games ORDER BY playedAt DESC")
    fun getAll(): Flow<List<Game>>

    @Insert
    suspend fun insert(game: Game)
}
