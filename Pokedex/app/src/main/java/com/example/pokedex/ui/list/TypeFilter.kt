package com.example.pokedex.ui.list

/**
 * Element (tip) Pokémona za filter na listi.
 * `apiName` ide ka PokeAPI-ju (`/type/{apiName}`), a `label` se prikazuje korisniku.
 */
data class PokemonType(val apiName: String, val label: String)

/** Tipovi ponuđeni u filteru (prva generacija). */
val pokemonTypes: List<PokemonType> = listOf(
    PokemonType("normal", "Normalni"),
    PokemonType("fire", "Vatra"),
    PokemonType("water", "Voda"),
    PokemonType("grass", "Trava"),
    PokemonType("electric", "Elektro"),
    PokemonType("ice", "Led"),
    PokemonType("fighting", "Borac"),
    PokemonType("poison", "Otrov"),
    PokemonType("ground", "Zemlja"),
    PokemonType("flying", "Leteći"),
    PokemonType("psychic", "Psiho"),
    PokemonType("bug", "Buba"),
    PokemonType("rock", "Stena"),
    PokemonType("ghost", "Duh"),
    PokemonType("dragon", "Zmaj")
)
