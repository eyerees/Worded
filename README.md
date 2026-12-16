# Worded – hra na hádání anglických slov (Wordle)

Mobilní aplikace pro Android v jazyce Kotlin. Hráč má 6 pokusů na uhodnutí tajného anglického slova o 5 písmenech. Po každém tipu se písmena obarví podle toho, jak blízko je správné řešení.

Semestrální projekt, předmět o vývoji mobilních aplikací (Kotlin), Univerzita Pardubice (akademický rok 2026/2027)

**Technologie:** Kotlin, Android (XML layouty + ViewBinding), MVVM (ViewModel + LiveData), Room (SQLite), JSON, RecyclerView, IntelliJ IDEA

## Pravidla hry

- Tajné slovo se náhodně vybere ze souboru `words.json`.
- Hráč zadá tip o 5 písmenech (musí to být existující anglické slovo z `valid_words.json`).
- 🟩 zelená = správné písmeno na správném místě
- 🟨 žlutá = písmeno ve slově je, ale jinde
- ⬜ šedá = písmeno ve slově není
- Hra končí výhrou, nebo po 6 neúspěšných pokusech. Výsledek se uloží do databáze.
- Na obrazovce **Statistiky** je počet her, procento výher, průměr pokusů a historie všech her.

## Požadavky ze zadání

- [x] Architektura MVVM (Model – Repository – ViewModel – View)
- [x] RecyclerView (herní mřížka 6 × 5, seznam odehraných her)
- [x] Ukládání dat do databáze (Room – výsledky her) a načítání slov z JSON souboru
- [x] Stav hry přežije otočení displeje (ViewModel)
- [x] Barvy pro světlý i tmavý režim
- [x] Vlastní layout pro otočení na šířku (statistiky i hlavní obrazovka: mřížka vlevo, ovládání vpravo)
- [x] Obsah se nekryje se stavovým řádkem, navigační lištou a klávesnicí (`Insets.kt`)
- [x] Unit testy vyhodnocení tipu (`GameLogicTest`)
- [x] Tlačítko pro přepnutí světlého a tmavého režimu (volba se uloží, rozehraná hra zůstane)
- [ ] Světlý i tmavý režim vyzkoušet na emulátoru

## Spuštění

1. Otevřít složku projektu v IntelliJ IDEA (plugin Android, Android SDK s platformou API 35).
2. Počkat na dokončení synchronizace Gradle.
3. Spustit konfiguraci `app` (▶) na emulátoru nebo telefonu.

Databáze `games.db` se vytvoří automaticky při prvním spuštění.

## Struktura projektu

| Soubor | Popis |
|---|---|
| `data/Game.kt` | Entita jedné odehrané hry (slovo, počet pokusů, výhra, čas) |
| `data/GameDao.kt` | Dotazy do tabulky `games` |
| `data/GameDatabase.kt` | Databáze Room |
| `data/GameRepository.kt` | Prostředník mezi ViewModelem a databází |
| `data/WordList.kt` | Načtení slov z `assets` (JSON) |
| `logic/GameLogic.kt` | Konstanty, stavy písmen a hry, funkce `evaluate` (vyhodnocení tipu) |
| `ui/GameViewModel.kt` | Stav hry, přijetí tipu, konec hry, uložení výsledku |
| `ui/GameAdapter.kt` | Adapter herní mřížky (RecyclerView) |
| `ui/MainActivity.kt` | Hlavní obrazovka |
| `ui/StatsViewModel.kt` | Načtení her z databáze a výpočet statistik |
| `ui/HistoryAdapter.kt` | Adapter seznamu odehraných her (RecyclerView) |
| `ui/StatsActivity.kt` | Obrazovka se statistikami a historií |
| `WordedApp.kt` | Při startu aplikace nastaví uložený světlý/tmavý režim |
| `ui/NightMode.kt` | Přepínání světlého a tmavého režimu, uložení volby (SharedPreferences) |
| `ui/Insets.kt` | Odsazení obsahu od systémových lišt a klávesnice |
| `res/layout-land/` | Layouty pro otočení na šířku (hlavní obrazovka, políčko mřížky, statistiky) |
| `assets/words.json` | Seznam slov, ze kterých se vybírá tajné slovo |
| `assets/valid_words.json` | Větší slovník, podle kterého se kontrolují tipy |
| `src/test/.../GameLogicTest.kt` | Testy funkce `evaluate` (spuštění: `./gradlew test`) |
