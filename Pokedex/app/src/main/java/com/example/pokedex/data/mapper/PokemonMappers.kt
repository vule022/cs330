package com.example.pokedex.data.mapper

import com.example.pokedex.data.local.entity.FavoriteEntity
import com.example.pokedex.data.local.entity.PokemonEntity
import com.example.pokedex.data.remote.dto.PokemonDetailDto
import com.example.pokedex.data.remote.dto.PokemonListItemDto
import com.example.pokedex.domain.model.Pokemon
import com.example.pokedex.domain.model.PokemonDetail
import com.example.pokedex.domain.model.Stat

/**
 * Maperi koji prevode podatke između slojeva (DTO ↔ domen ↔ entity).
 * Demonstriraju funkcionalni Kotlin: `map`, lambda izrazi, `?:`.
 */

/** Zvanična artwork slika se gradi iz ID-a (pouzdanija od `front_default`). */
fun officialArtworkUrl(id: Int): String =
    "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$id.png"

/** Iz URL-a oblika ".../pokemon/25/" izvlači ID (25). */
fun extractIdFromUrl(url: String): Int =
    url.trimEnd('/').substringAfterLast('/').toIntOrNull() ?: 0

// --- Remote (DTO) -> Domen ---

fun PokemonListItemDto.toDomain(): Pokemon {
    val id = extractIdFromUrl(url)
    return Pokemon(
        id = id,
        name = name.replaceFirstChar { it.uppercase() },
        imageUrl = officialArtworkUrl(id)
    )
}

fun PokemonDetailDto.toDomain(): PokemonDetail = PokemonDetail(
    id = id,
    name = name.replaceFirstChar { it.uppercase() },
    imageUrl = sprites?.other?.officialArtwork?.frontDefault
        ?: sprites?.frontDefault
        ?: officialArtworkUrl(id),
    height = height ?: 0,
    weight = weight ?: 0,
    baseExperience = baseExperience ?: 0,
    types = types.orEmpty().map { it.type.name },
    abilities = abilities.orEmpty().map { it.ability.name },
    stats = stats.orEmpty().map { Stat(name = it.stat.name, value = it.baseStat) }
)

// --- Domen <-> Entity (Room) ---

fun Pokemon.toEntity(): PokemonEntity = PokemonEntity(id, name, imageUrl)

fun PokemonEntity.toDomain(): Pokemon = Pokemon(id, name, imageUrl)

fun FavoriteEntity.toDomain(): Pokemon = Pokemon(id, name, imageUrl)

fun PokemonDetail.toFavoriteEntity(): FavoriteEntity = FavoriteEntity(id, name, imageUrl)
