package cz.upce.worded.data

import kotlinx.coroutines.flow.Flow

class GameRepository(private val dao: GameDao) {

    val games: Flow<List<Game>> = dao.getAll()

    suspend fun insert(game: Game) = dao.insert(game)
}
