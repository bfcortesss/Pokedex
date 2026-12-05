# Pokédex for Android

Browse the first 50 Pokémon from PokéAPI, then tap a name to see its sprite, Pokédex number, types, and base stats. I built this app in Kotlin and Jetpack Compose for my Mobile App Development course at MSU Denver.

## What the app does

- Browse a scrollable list of Pokémon loaded from PokéAPI.
- Open a detail screen to see the selected Pokémon’s sprite, ID, height, weight, types, and base stats.
- See a loading indicator while data is being fetched and an error message if the request fails.

## How it works

- **Jetpack Compose and Navigation:** A `LazyColumn` renders the list. Tapping a row passes the Pokémon’s name to the detail screen, which requests its full record.
- **ViewModel and StateFlow:** The list and detail screens observe the same `PokemonViewModel`. It launches requests with Kotlin coroutines and exposes data, loading, and error state separately from the UI.
- **Ktor, Kotlin Serialization, and Coil:** Ktor fetches the list and detail responses, Kotlin Serialization maps them to typed models, and Coil loads the detail sprite. The app fetches detailed records on demand rather than requesting one for every list item at launch.

## Run locally

1. Clone this repository and open the `Pokedex` folder in Android Studio.

   ```bash
   git clone https://github.com/bfcortesss/Pokedex.git
   ```

2. Use a [version of Android Studio compatible with AGP 9.1.1](https://developer.android.com/build/releases/agp-9-1-0-release-notes) with JDK 17 and install the Android SDK Platform 36.1 in SDK Manager. Let Gradle finish syncing.
3. Run the `app` configuration on an emulator or device running Android 7.0 (API 24) or newer. An internet connection is required to load data and sprites; no API key is needed.

Data and sprites are provided by [PokéAPI](https://pokeapi.co/).
