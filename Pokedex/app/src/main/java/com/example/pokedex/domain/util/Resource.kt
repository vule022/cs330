package com.example.pokedex.domain.util

/**
 * Omotač za rezultat operacije koja može uspeti, biti u toku ili pasti.
 * `sealed class` omogućava iscrpno `when` grananje u UI sloju;
 * kompajler garantuje da su svi slučajevi obrađeni.
 */
sealed class Resource<out T> {
    data class Success<out T>(val data: T) : Resource<T>()
    data class Error(val message: String) : Resource<Nothing>()
    data object Loading : Resource<Nothing>()
}
