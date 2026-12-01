package cz.upce.wordguess.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import cz.upce.wordguess.R
import cz.upce.wordguess.databinding.ItemTileBinding
import cz.upce.wordguess.logic.LetterState
import cz.upce.wordguess.logic.Tile

// Adapter převádí seznam políček na mřížku v RecyclerView
class GameAdapter : RecyclerView.Adapter<GameAdapter.TileViewHolder>() {

    private var tiles: List<Tile> = emptyList()

    fun setTiles(newTiles: List<Tile>) {
        tiles = newTiles
        notifyDataSetChanged() // mřížka má jen 30 políček, takže stačí překreslit vše
    }

    // ViewHolder drží odkazy na prvky jednoho políčka
    class TileViewHolder(val binding: ItemTileBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TileViewHolder {
        val binding = ItemTileBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TileViewHolder(binding)
    }

    override fun getItemCount() = tiles.size

    override fun onBindViewHolder(holder: TileViewHolder, position: Int) {
        val tile = tiles[position]
        val context = holder.itemView.context

        val backgroundColor = when (tile.state) {
            LetterState.EMPTY -> R.color.tile_empty
            LetterState.ABSENT -> R.color.tile_absent
            LetterState.PRESENT -> R.color.tile_present
            LetterState.CORRECT -> R.color.tile_correct
        }
        val textColor = if (tile.state == LetterState.EMPTY) R.color.text_primary else R.color.tile_text

        holder.binding.textLetter.text = tile.letter
        holder.binding.textLetter.setTextColor(ContextCompat.getColor(context, textColor))
        holder.binding.cardTile.setCardBackgroundColor(ContextCompat.getColor(context, backgroundColor))
    }
}
