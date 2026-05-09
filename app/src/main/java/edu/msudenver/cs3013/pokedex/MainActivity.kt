package edu.msudenver.cs3013.pokedex

/*
*
*
* CS3013 | MobileAppDevelopment Spring | Final Project - Pokedex |
* By: Brian Flores | May 7th, 2026
*
*
*  */

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import edu.msudenver.cs3013.pokedex.navigation.PokedexNav
import edu.msudenver.cs3013.pokedex.ui.theme.PokedexTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PokedexTheme {
                PokedexNav()
            }
        }
    }
}