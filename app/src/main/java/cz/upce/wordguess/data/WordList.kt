package cz.upce.wordguess.data

import android.content.Context
import org.json.JSONArray

// Načte seznam slov ze souboru assets/words.json
object WordList {

    fun load(context: Context): List<String> {
        val text = context.assets.open("words.json").bufferedReader().use { it.readText() }
        val array = JSONArray(text)
        return List(array.length()) { array.getString(it) }
    }
}
