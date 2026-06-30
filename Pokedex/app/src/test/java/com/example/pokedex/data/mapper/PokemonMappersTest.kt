package com.example.pokedex.data.mapper

import com.example.pokedex.data.remote.dto.NamedApiResourceDto
import com.example.pokedex.data.remote.dto.PokemonDetailDto
import com.example.pokedex.data.remote.dto.PokemonListItemDto
import com.example.pokedex.data.remote.dto.StatSlotDto
import com.example.pokedex.data.remote.dto.TypeSlotDto
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Jedinični testovi mapera. Proveravaju izvlačenje ID-a iz URL-a i
 * pravilno prevođenje DTO -> domen.
 */
class PokemonMappersTest {

    @Test
    fun `extractIdFromUrl vadi ispravan id`() {
        assertEquals(25, extractIdFromUrl("https://pokeapi.co/api/v2/pokemon/25/"))
        assertEquals(1, extractIdFromUrl("https://pokeapi.co/api/v2/pokemon/1"))
    }

    @Test
    fun `list item dto se mapira u domen sa velikim pocetnim slovom`() {
        val dto = PokemonListItemDto(name = "pikachu", url = "https://pokeapi.co/api/v2/pokemon/25/")

        val domain = dto.toDomain()

        assertEquals(25, domain.id)
        assertEquals("Pikachu", domain.name)
        assertEquals(officialArtworkUrl(25), domain.imageUrl)
    }

    @Test
    fun `detail dto se mapira u domen ukljucujuci tipove i statistike`() {
        val dto = PokemonDetailDto(
            id = 6,
            name = "charizard",
            height = 17,
            weight = 905,
            baseExperience = 267,
            sprites = null,
            types = listOf(
                TypeSlotDto(slot = 1, type = NamedApiResourceDto("fire", "")),
                TypeSlotDto(slot = 2, type = NamedApiResourceDto("flying", ""))
            ),
            abilities = null,
            stats = listOf(
                StatSlotDto(baseStat = 78, stat = NamedApiResourceDto("hp", "")),
                StatSlotDto(baseStat = 84, stat = NamedApiResourceDto("attack", ""))
            )
        )

        val domain = dto.toDomain()

        assertEquals("Charizard", domain.name)
        assertEquals(listOf("fire", "flying"), domain.types)
        assertEquals(2, domain.stats.size)
        assertEquals("hp", domain.stats[0].name)
        assertEquals(78, domain.stats[0].value)
        // imageUrl pada na official artwork jer su sprites null (null sigurnost).
        assertEquals(officialArtworkUrl(6), domain.imageUrl)
    }
}
