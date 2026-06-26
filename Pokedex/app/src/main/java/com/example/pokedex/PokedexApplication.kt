package com.example.pokedex

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Ulazna tačka Hilt grafa zavisnosti.
 * Mora biti registrovana u AndroidManifest.xml (android:name).
 */
@HiltAndroidApp
class PokedexApplication : Application()
