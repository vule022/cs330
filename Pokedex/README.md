# Pokédex

> Nativna Android aplikacija (Kotlin + Jetpack Compose) za pregled Pokémona sa
> [PokeAPI](https://pokeapi.co): pretraga, filtriranje po tipu, ekran detalja sa
> statistikama i lista omiljenih koja radi i bez interneta.

Seminarski rad / tehnička dokumentacija projekta.

---

## Sadržaj

- [Pokédex](#pokédex)
  - [Sadržaj](#sadržaj)
  - [1. Uvod i cilj](#1-uvod-i-cilj)
  - [2. Korišćene tehnologije](#2-korišćene-tehnologije)
  - [3. Arhitektura](#3-arhitektura)
  - [4. Struktura projekta](#4-struktura-projekta)
  - [5. Funkcionalnosti i ekrani](#5-funkcionalnosti-i-ekrani)
    - [5.1 Lista Pokémona](#51-lista-pokémona)
    - [5.2 Detalji Pokémona](#52-detalji-pokémona)
    - [5.3 Omiljeni](#53-omiljeni)
    - [5.4 Tamna tema (dark mode)](#54-tamna-tema-dark-mode)
  - [6. Tehnički detalji po slojevima](#6-tehnički-detalji-po-slojevima)
    - [6.1 Data sloj](#61-data-sloj)
    - [6.2 Domain sloj](#62-domain-sloj)
    - [6.3 UI sloj](#63-ui-sloj)
    - [6.4 Sloj ubrizgavanja zavisnosti (DI)](#64-sloj-ubrizgavanja-zavisnosti-di)
  - [7. Tok podataka (offline-first)](#7-tok-podataka-offline-first)
  - [8. Testiranje](#8-testiranje)
  - [9. Mogući dalji razvoj](#9-mogući-dalji-razvoj)

---

## 1. Uvod i cilj

Pokédex je mobilna aplikacija koja korisniku omogućava da pregleda Pokémone, pretraži
ih po imenu, filtrira po tipu (elementu), pogleda detaljne statistike pojedinačnog
Pokémona i sačuva omiljene tako da im može pristupiti i kada nema internet konekcije.

Cilj projekta je demonstracija modernog Android razvoja: deklarativni UI sa Jetpack
Compose, reaktivno upravljanje stanjem pomoću Kotlin korutina i `Flow`-a, čista
slojevita arhitektura (MVVM + Clean Architecture), ubrizgavanje zavisnosti (Hilt),
rad sa REST servisom (Retrofit) i lokalna perzistencija (Room) po offline-first principu.

Izvor podataka je javni REST servis **PokeAPI** (`https://pokeapi.co/api/v2/`), a slike
Pokémona se učitavaju asinhrono sa zvaničnog artwork repozitorijuma.

---

## 2. Korišćene tehnologije

| Oblast | Tehnologija | Verzija |
|---|---|---|
| Jezik | Kotlin | 2.0.21 |
| UI | Jetpack Compose (BOM) | 2024.12.01 |
| Dizajn | Material 3 | (preko Compose BOM) |
| Navigacija | Navigation Compose | 2.8.5 |
| Ubrizgavanje zavisnosti | Hilt | 2.52 |
| Mreža | Retrofit + Gson konverter | 2.11.0 |
| HTTP klijent | OkHttp + logging interceptor | 4.12.0 |
| Baza podataka | Room (SQLite) | 2.6.1 |
| Asinhronost | Kotlin Coroutines + Flow | 1.9.0 |
| Učitavanje slika | Coil | 2.7.0 |
| Testiranje | JUnit, Espresso, Coroutines Test | 4.13.2 / 3.6.1 |
| Build | Android Gradle Plugin / Gradle | 8.7.3 / 8.11.1 |

Dodatno: KSP (Kotlin Symbol Processing) za generisanje Room i Hilt koda, centralizovano
upravljanje verzijama preko `gradle/libs.versions.toml`.

**Ciljne platforme:** `minSdk = 24` (Android 7.0), `targetSdk = 35` (Android 15), JVM target 17.

---

## 3. Arhitektura

Aplikacija koristi **MVVM** obrazac u kombinaciji sa **Clean Architecture** podelom na tri
sloja. Zavisnosti idu samo nadole (UI zavisi od domena, domen ne zna za UI ni za konkretne
implementacije):

```
+---------------------------------------------------------+
|  UI sloj (ui/)                                          |
|  - Compose ekrani (stateful) + Content (stateless)      |
|  - ViewModel-i (stanje + logika prezentacije)           |
+----------------------------+----------------------------+
                             | zavisi od
+----------------------------v----------------------------+
|  Domain sloj (domain/)                                  |
|  - Modeli (Pokemon, PokemonDetail)                      |
|  - Interfejs repozitorijuma (ugovor)                    |
|  - Resource omotač (Success / Error / Loading)          |
+----------------------------^----------------------------+
                             | implementira
+----------------------------+----------------------------+
|  Data sloj (data/)                                      |
|  - Remote: Retrofit servis (PokeAPI)                    |
|  - Local: Room baza + DAO                               |
|  - Mapper-i: DTO  domen  entity                         |
|  - Repository implementacija (offline-first)            |
+---------------------------------------------------------+
```

Ključna ideja: UI sloj zavisi od **interfejsa** `PokemonRepository`, a ne od konkretne
klase. Hilt u vreme izvršavanja ubrizgava `PokemonRepositoryImpl`. Zahvaljujući tome, u
testovima se umesto prave implementacije lako ubacuje lažni (fake) repozitorijum.

Aplikacija je **single-activity**: postoji samo `MainActivity`, a svi ekrani su Compose
funkcije kroz koje se kreće Navigation Compose.

---

## 4. Struktura projekta

```
Pokedex/
├── app/
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   └── java/com/example/pokedex/
│       │       ├── MainActivity.kt            # jedina Activity, postavlja Compose sadržaj
│       │       ├── PokedexApplication.kt      # ulazna tačka Hilt grafa
│       │       ├── ui/
│       │       │   ├── list/                  # ekran liste + ViewModel + kartica + filteri
│       │       │   ├── detail/                # ekran detalja + ViewModel
│       │       │   ├── favorites/             # ekran omiljenih + ViewModel
│       │       │   ├── navigation/            # rute (Screen) + NavHost (PokedexNavGraph)
│       │       │   └── theme/                 # boje, tipografija, Material 3 tema
│       │       ├── domain/
│       │       │   ├── model/                 # Pokemon, PokemonDetail, Stat
│       │       │   ├── repository/            # PokemonRepository (interfejs)
│       │       │   └── util/                  # Resource (sealed class)
│       │       ├── data/
│       │       │   ├── remote/                # PokeApiService (Retrofit) + DTO klase
│       │       │   ├── local/                 # Room baza, DAO, entity klase
│       │       │   ├── mapper/                # konverzije DTO/domen/entity
│       │       │   └── repository/            # PokemonRepositoryImpl
│       │       └── di/                        # Hilt moduli (Network, Database, Repository)
│       ├── test/                             # jedinični testovi (ViewModel, maperi)
│       └── androidTest/                      # Compose UI testovi
├── gradle/libs.versions.toml                 # centralizovane verzije zavisnosti
└── build.gradle.kts / settings.gradle.kts    # build konfiguracija
```

---

## 5. Funkcionalnosti i ekrani

Aplikacija ima tri ekrana povezana navigacijom: **Lista → Detalji** i **Lista → Omiljeni**.

### 5.1 Lista Pokémona

| Osnovni prikaz | Pretraga | Filter po tipu |
|---|---|---|
| ![Ekran liste](docs/screenshots/list.png) | ![Pretraga](docs/screenshots/list_search.png) | ![Filter po tipu](docs/screenshots/list_filter.png) |

- Naslovna traka „Pokédex" sa dugmetom (srce) za prelazak na omiljene.
- Polje za pretragu po imenu (filtriranje u realnom vremenu, bez razlikovanja velikih i malih slova).
- Vodoravna lista čipova za filter po tipu (vatra, voda, trava, ...); ponovni klik na isti čip isključuje filter.
- Mreža sa dve kolone (`LazyVerticalGrid`); svaka kartica prikazuje sliku, redni broj (#001) i ime.
- Klik na karticu vodi na ekran detalja.

### 5.2 Detalji Pokémona

![Ekran detalja](docs/screenshots/detail.png)

- Velika slika (zvanični artwork), redni broj i ime.
- Tipovi prikazani kao obojeni čipovi (svaki tip ima svoju boju).
- Osnovni podaci: visina, težina, bazni XP.
- Statistike (HP, Attack, Defense, Sp. Atk, Sp. Def, Speed) sa vrednošću i trakom napretka.
- Dugme (srce) za dodavanje/uklanjanje iz omiljenih; stanje se trajno čuva u bazi.

### 5.3 Omiljeni

| Sa sačuvanim Pokémonima | Prazno stanje |
|---|---|
| ![Ekran omiljenih](docs/screenshots/favorites.png) | ![Prazni omiljeni](docs/screenshots/favorites_empty.png) |

- Lista omiljenih Pokémona učitana iz lokalne Room baze, dostupna i bez interneta.
- Ako nema sačuvanih, prikazuje se poruka sa uputstvom kako da se dodaju.
- Klik na karticu vodi na ekran detalja.

### 5.4 Tamna tema (dark mode)

![Tamna tema](docs/screenshots/dark_mode.png)

- Tema se automatski prilagođava sistemskom podešavanju (svetla/tamna), preko Material 3.

---

## 6. Tehnički detalji po slojevima

### 6.1 Data sloj

**Remote (`data/remote/`).** `PokeApiService` je Retrofit interfejs sa endpointima za listu
Pokémona, detalje pojedinačnog Pokémona i listu po tipu. Mrežne zavisnosti (OkHttp sa
logging interceptorom, Retrofit sa Gson konverterom, bazni URL `https://pokeapi.co/api/v2/`)
obezbeđuje `NetworkModule` preko Hilt-a. Odgovori se preslikavaju u DTO klase; polja koja
API ponekad izostavi su `nullable` (null sigurnost u Kotlinu).

**Local (`data/local/`).** `PokedexDatabase` je Room baza (`pokedex.db`) sa dve tabele:
keš liste (`pokemon`) i omiljeni (`favorites`). `PokemonDao` izlaže upite, pri čemu oni koji
vraćaju `Flow` automatski emituju nove vrednosti čim se podaci u bazi promene, što UI čini
reaktivnim bez ručnog osvežavanja.

**Mapper-i (`data/mapper/`).** Čiste funkcije koje prevode podatke između slojeva
(DTO u domen u entity). Time se domenski modeli drže nezavisnim od oblika mrežnog odgovora.

**Repozitorijum (`data/repository/`).** `PokemonRepositoryImpl` objedinjuje mrežu i bazu po
offline-first principu i sve rezultate izlaže kroz `Resource` omotač:

```kotlin
override fun getPokemonList(): Flow<Resource<List<Pokemon>>> = flow {
    emit(Resource.Loading)

    // 1) Keš iz baze (ako postoji): trenutan prikaz, radi i offline.
    val cached = dao.getCachedPokemon().map { it.toDomain() }
    if (cached.isNotEmpty()) emit(Resource.Success(cached))

    // 2) Osvežavanje sa mreže.
    try {
        val remote = api.getPokemonList().results.map { it.toDomain() }
        dao.upsertPokemon(remote.map { it.toEntity() })
        emit(Resource.Success(remote))
    } catch (e: IOException) {
        if (cached.isEmpty()) emit(Resource.Error("Nema internet konekcije, a keš je prazan."))
    }
}
```

### 6.2 Domain sloj

Sadrži poslovne modele (`Pokemon`, `PokemonDetail`, `Stat`), interfejs repozitorijuma i
`Resource` omotač. `Resource` je `sealed class` sa tri stanja, što omogućava iscrpno `when`
grananje u UI sloju (kompajler garantuje da su svi slučajevi obrađeni):

```kotlin
sealed class Resource<out T> {
    data class Success<out T>(val data: T) : Resource<T>()
    data class Error(val message: String) : Resource<Nothing>()
    data object Loading : Resource<Nothing>()
}
```

### 6.3 UI sloj

Svaki ekran je par: **stateful** Compose funkcija povezana sa ViewModel-om i **stateless**
sadržaj koji prima gotovo stanje (lakše testiranje). Stanje se izlaže kao `StateFlow`, a UI
ga prikuplja na lifecycle-aware način.

`PokemonListViewModel` kombinuje više izvora (listu, tekst pretrage, izabrani tip i rezultat
filtera po tipu) u jedinstveno stanje pomoću `combine`:

```kotlin
val state: StateFlow<PokemonListState> =
    combine(
        repository.getPokemonList(),
        searchQuery,
        selectedType,
        typeFilter
    ) { listResource, query, type, typeResult ->
        // ... mapiranje u PokemonListState (Loading / Error / Success + filtriranje)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), PokemonListState(isLoading = true))
```

Promena izabranog tipa preko `flatMapLatest` automatski otkazuje prethodni mrežni poziv i
pokreće novi, čime se izbegavaju zastareli rezultati.

**Navigacija.** Rute su definisane kao `sealed class Screen` (List, Detail, Favorites), a
`PokedexNavGraph` ih povezuje u `NavHost`. ID Pokémona se prosleđuje kao navigacioni argument
i u `PokemonDetailViewModel` čita preko `SavedStateHandle`.

**Tema.** Material 3 sa automatskim biranjem svetle/tamne šeme prema sistemu; mapa boja po
tipu Pokémona koristi se za čipove i ekran detalja.

### 6.4 Sloj ubrizgavanja zavisnosti (DI)

Hilt moduli (svi `@Singleton`):

- `NetworkModule` (OkHttp, Retrofit i `PokeApiService`).
- `DatabaseModule` (Room baza i `PokemonDao`).
- `RepositoryModule` (vezuje interfejs `PokemonRepository` za `PokemonRepositoryImpl`).

`PokedexApplication` (anotacija `@HiltAndroidApp`) je koren grafa, a `MainActivity`
(`@AndroidEntryPoint`) omogućava injekciju u Compose ekrane.

---

## 7. Tok podataka (offline-first)

Primer: otvaranje ekrana liste.

1. ViewModel se pretplaćuje na `repository.getPokemonList()`.
2. Repozitorijum odmah emituje `Loading` (UI prikazuje indikator).
3. Ako u Room bazi postoji keš, emituje se `Success` sa keširanim podacima (trenutan prikaz, radi i offline).
4. Paralelno se podaci povlače sa PokeAPI, upisuju u keš i emituje se osveženi `Success`.
5. Ako mreža padne, a keš postoji, korisnik i dalje vidi keširane podatke; ako je keš prazan, emituje se `Error`.

Omiljeni su u potpunosti offline: čuvaju se u tabeli `favorites` i čitaju kao `Flow`, pa se
lista sama ažurira čim se nešto doda ili ukloni.

---

## 8. Testiranje

- **Jedinični testovi** (`app/src/test/`):
  - `PokemonListViewModelTest` proverava logiku pretrage i filtriranja koristeći lažni (fake) repozitorijum.
  - `PokemonMappersTest` proverava izvlačenje ID-a iz URL-a i prevođenje DTO u domenski model.
  - `MainDispatcherRule` je JUnit pravilo koje zamenjuje Main dispatcher test dispatcher-om radi determinističkog testiranja korutina.
- **UI testovi** (`app/src/androidTest/`):
  - `PokemonListContentTest` je Compose UI test stateless sadržaja liste (bez Hilt-a, stanje se prosleđuje direktno).

Pokretanje:

```bash
./gradlew test                   # jedinični testovi
./gradlew connectedAndroidTest   # instrumentisani / UI testovi (traži pokrenut emulator)
```

---
## 9. Mogući dalji razvoj

- Paginacija liste (učitavanje u stranicama umesto svih odjednom).
- Keširanje detalja i slika za potpuni offline rad.
- Sortiranje i napredni filteri (po više tipova, po statistikama).
- Animacije prelaza između ekrana i deljeni elementi (shared element transitions).
- Lokalizacija (više jezika) i podešavanja teme.