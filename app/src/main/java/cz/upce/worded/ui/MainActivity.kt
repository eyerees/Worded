package cz.upce.worded.ui

import android.content.Intent
import android.os.Bundle
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import cz.upce.worded.R
import cz.upce.worded.databinding.ActivityMainBinding
import cz.upce.worded.logic.GameStatus
import cz.upce.worded.logic.WORD_LENGTH

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: GameViewModel by viewModels()
    private val adapter = GameAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.addSystemBarsPadding()

        binding.recyclerBoard.layoutManager = GridLayoutManager(this, WORD_LENGTH)
        binding.recyclerBoard.adapter = adapter

        viewModel.board.observe(this) { tiles -> adapter.setTiles(tiles) }
        viewModel.status.observe(this) { status -> showStatus(status) }

        binding.buttonGuess.setOnClickListener { onGuessClicked() }
        // Enter (Hotovo) na klávesnici odešle tip stejně jako tlačítko
        binding.editGuess.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                onGuessClicked()
                true
            } else {
                false
            }
        }
        binding.buttonNewGame.setOnClickListener {
            viewModel.newGame()
            binding.editGuess.text.clear()
        }
        binding.buttonStats.setOnClickListener {
            startActivity(Intent(this, StatsActivity::class.java))
        }

        // Tlačítko nabízí vždy ten opačný režim, než jaký je zrovna zapnutý
        binding.buttonTheme.setText(
            if (NightMode.isNight(this)) R.string.theme_light else R.string.theme_dark
        )
        binding.buttonTheme.setOnClickListener { NightMode.toggle(this) }
    }

    private fun onGuessClicked() {
        val accepted = viewModel.submitGuess(binding.editGuess.text.toString())
        if (accepted) {
            binding.editGuess.text.clear()
        } else {
            Toast.makeText(this, R.string.invalid_guess, Toast.LENGTH_SHORT).show()
        }
    }

    private fun showStatus(status: GameStatus) {
        val playing = status == GameStatus.PLAYING
        binding.editGuess.isEnabled = playing
        binding.buttonGuess.isEnabled = playing
        binding.textStatus.text = when (status) {
            GameStatus.PLAYING -> getString(R.string.status_playing)
            GameStatus.WON -> getString(R.string.status_won)
            GameStatus.LOST -> getString(R.string.status_lost, viewModel.answer.uppercase())
        }
    }
}
