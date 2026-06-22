package com.example.pokedex.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * Odgovor sa `GET /pokemon/{id}`. Polja koja API ponekad izostavi su nullable
 * (null sigurnost u Kotlinu).
 */
data class PokemonDetailDto(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("height") val height: Int?,
    @SerializedName("weight") val weight: Int?,
    @SerializedName("base_experience") val baseExperience: Int?,
    @SerializedName("sprites") val sprites: SpritesDto?,
    @SerializedName("types") val types: List<TypeSlotDto>?,
    @SerializedName("abilities") val abilities: List<AbilitySlotDto>?,
    @SerializedName("stats") val stats: List<StatSlotDto>?
)

data class SpritesDto(
    @SerializedName("front_default") val frontDefault: String?,
    @SerializedName("other") val other: OtherSpritesDto?
)

data class OtherSpritesDto(
    @SerializedName("official-artwork") val officialArtwork: OfficialArtworkDto?
)

data class OfficialArtworkDto(
    @SerializedName("front_default") val frontDefault: String?
)

data class TypeSlotDto(
    @SerializedName("slot") val slot: Int,
    @SerializedName("type") val type: NamedApiResourceDto
)

data class AbilitySlotDto(
    @SerializedName("is_hidden") val isHidden: Boolean,
    @SerializedName("ability") val ability: NamedApiResourceDto
)

data class StatSlotDto(
    @SerializedName("base_stat") val baseStat: Int,
    @SerializedName("stat") val stat: NamedApiResourceDto
)

data class NamedApiResourceDto(
    @SerializedName("name") val name: String,
    @SerializedName("url") val url: String
)
