package cz.upce.wordguess.data

import kotlinx.coroutines.flow.Flow

// Repository = prostředník mezi ViewModelem a databází
class GameRepository(private val dao: GameDao) {

    val games: Flow<List<Game>> = dao.getAll()

    suspend fun insert(game: Game) = dao.insert(game)
}
