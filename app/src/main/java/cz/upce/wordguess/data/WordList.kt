package cz.upce.wordguess.data

import android.content.Context
import org.json.JSONArray

// Načte seznamy slov ze složky assets
object WordList {

    // Slova, ze kterých se vybírá tajné slovo (words.json)
    fun load(context: Context): List<String> = readFile(context, "words.json")

    // Všechna slova, která hráč smí zadat jako tip (valid_words.json)
    fun loadValid(context: Context): Set<String> = readFile(context, "valid_words.json").toSet()

    private fun readFile(context: Context, fileName: String): List<String> {
        val text = context.assets.open(fileName).bufferedReader().use { it.readText() }
        val array = JSONArray(text)
        return List(array.length()) { array.getString(it) }
    }
}
