package cz.upce.worded.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import cz.upce.worded.R
import cz.upce.worded.data.Game
import cz.upce.worded.databinding.ItemGameBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// Adapter převádí seznam odehraných her na seznam v RecyclerView
class HistoryAdapter : RecyclerView.Adapter<HistoryAdapter.GameViewHolder>() {

    private var games: List<Game> = emptyList()
    private val dateFormat = SimpleDateFormat("d. M. yyyy HH:mm", Locale.getDefault())

    fun setGames(newGames: List<Game>) {
        games = newGames
        notifyDataSetChanged()
    }

    class GameViewHolder(val binding: ItemGameBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GameViewHolder {
        val binding = ItemGameBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return GameViewHolder(binding)
    }

    override fun getItemCount() = games.size

    override fun onBindViewHolder(holder: GameViewHolder, position: Int) {
        val game = games[position]
        val context = holder.itemView.context

        holder.binding.textWord.text = game.word.uppercase()
        holder.binding.textDate.text = dateFormat.format(Date(game.playedAt))

        // Výhra = zelená, prohra = šedá
        if (game.won) {
            holder.binding.textResult.text = context.getString(R.string.result_won, game.attempts)
            holder.binding.textResult.setTextColor(ContextCompat.getColor(context, R.color.tile_correct))
        } else {
            holder.binding.textResult.text = context.getString(R.string.result_lost)
            holder.binding.textResult.setTextColor(ContextCompat.getColor(context, R.color.tile_absent))
        }
    }
}
