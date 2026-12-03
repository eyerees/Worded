# Word Guess – hra na hádání anglických slov (Wordle)

Mobilní aplikace pro Android v jazyce Kotlin. Hráč má 6 pokusů na uhodnutí tajného anglického slova o 5 písmenech. Po každém tipu se písmena obarví podle toho, jak blízko je správné řešení.

Semestrální projekt, předmět o vývoji mobilních aplikací (Kotlin), Univerzita Pardubice (akademický rok 2026/2027)
**Technologie:** Kotlin, Android (XML layouty + ViewBinding), MVVM (ViewModel + LiveData), Room (SQLite), JSON, RecyclerView, IntelliJ IDEA

## Pravidla hry

- Tajné slovo se náhodně vybere ze souboru `words.json`.
- Hráč zadá tip o 5 písmenech.
- 🟩 zelená = správné písmeno na správném místě
- 🟨 žlutá = písmeno ve slově je, ale jinde
- ⬜ šedá = písmeno ve slově není
- Hra končí výhrou, nebo po 6 neúspěšných pokusech. Výsledek se uloží do databáze.

## Stav práce

Legenda: `[x]` hotovo (napsáno v kódu), `[ ]` zbývá udělat. To, co je ověřené v běžící aplikaci, je zvlášť v části *Ověření*.

### Požadavky z předmětu

- [x] Architektura MVVM (Model – Repository – ViewModel – View)
- [x] RecyclerView (herní mřížka 6 × 5)
- [x] Ukládání dat do databáze (Room – výsledky her) a načítání slov z JSON souboru
- [x] Stav hry přežije otočení displeje (ViewModel)
- [ ] Vlastní layout pro otočení na šířku (zatím jen ScrollView)
- [x] Barvy pro světlý i tmavý režim
- [ ] Noční režim vyzkoušet a doladit
- [ ] Git: pravidelné commity, aktivní účast všech členů týmu
- [ ] Prezentace rozpracované aplikace v zápočtovém týdnu

### Priority funkcí

- **Nutné:** hádání pětipísmenných slov (hotovo), šest pokusů (hotovo), barvy písmen (hotovo), náhodné slovo (hotovo), kontrola slova ve slovníku (hotovo)
- **Doporučené:** statistiky, denní výzva, historie her
- **Volitelné:** výběr obtížnosti, žebříček

### Praktická část (aplikace)

#### Základ

- [x] Založení projektu (Kotlin, Android, ViewBinding)
- [x] Slovník: `words.json` v `assets` (450 anglických slov)
- [x] Výběr náhodného tajného slova
- [x] Herní mřížka 6 × 5 (RecyclerView + GridLayoutManager)
- [x] Zadání tipu (políčko + tlačítko Hádej)
- [x] Vyhodnocení tipu (zelená / žlutá / šedá, včetně opakovaných písmen)
- [x] Konec hry: výhra nebo prohra po 6 pokusech
- [x] Nová hra
- [x] Uložení výsledku hry do databáze Room

#### Ovládání a hratelnost

- [ ] Vlastní klávesnice na obrazovce (barevně podle použitých písmen)
- [ ] Zadávání písmen přímo do aktuálního řádku mřížky
- [x] Kontrola, že tip je existující anglické slovo (druhý, větší slovník `valid_words.json`)
- [ ] Animace odhalení písmen
- [ ] Uložení rozehrané hry (přežije i ukončení aplikace)
- [ ] Nastavení (např. délka slova)
- [ ] Výběr obtížnosti (např. počet pokusů nebo druh slov)

#### Herní režimy

- [x] Classic: náhodné pětipísmenné slovo (hotovo, aktuální hra)
- [ ] Endless: hra bez konce, po každé hře hned další slovo, počítá se série výher
- [ ] Daily: slovo dne vybrané podle data, pro všechny stejné
- [ ] Výběr režimu na úvodní obrazovce
- [ ] Režim hry uložený v databázi (statistiky podle režimu)
- [ ] Daily: jen jedna hra denně (zobrazit, že dnešní už je odehraná)

#### Statistiky

- [ ] Obrazovka se statistikami (odehráno, procento výher, průměr pokusů)
- [ ] Rozložení výher podle počtu pokusů
- [ ] Série výher za sebou
- [ ] Seznam odehraných her (RecyclerView z databáze)
- [ ] Žebříček nejlepších výsledků (lokálně z databáze)

#### Vzhled

- [ ] Layout pro otočení na šířku
- [ ] Doladění vzhledu (ikona aplikace, témata, názvy)

### Testování a ověření

- [x] Projekt se sestaví (Gradle sync + build)
- [x] Aplikace běží na emulátoru nebo telefonu
- [ ] Hra se dá dohrát a výsledek se uloží do databáze
- [ ] Otočení displeje nezmění rozehranou hru
- [ ] Tmavý režim vypadá dobře
- [ ] Unit testy vyhodnocení tipu (opakovaná písmena)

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
| `data/WordList.kt` | Načtení slov z `assets/words.json` |
| `logic/GameLogic.kt` | Konstanty, stavy písmen a hry, funkce `evaluate` (vyhodnocení tipu) |
| `ui/GameViewModel.kt` | Stav hry, přijetí tipu, konec hry, uložení výsledku |
| `ui/GameAdapter.kt` | Adapter mřížky (RecyclerView) |
| `ui/MainActivity.kt` | Hlavní obrazovka |
| `res/layout/activity_main.xml` | Layout hlavní obrazovky |
| `res/layout/item_tile.xml` | Jedno políčko mřížky |
| `res/values/colors.xml`, `res/values-night/colors.xml` | Barvy pro světlý a tmavý režim |
| `assets/words.json` | Seznam slov, ze kterých se vybírá tajné slovo |
| `assets/valid_words.json` | Větší slovník (asi 3600 slov), podle kterého se kontrolují tipy |
