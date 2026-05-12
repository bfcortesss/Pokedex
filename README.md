# Pokédex App | Brian Flores | Mobile App Development |

## What the App Does

This app is a simple Pokédex built with Jetpack Compose. When the app launches, it connects to the 
PokeAPI and displays a scrollable list of Pokémon. Each row shows the Pokémon's name, 
Pokédex number, and sprite preview. 

The user can tap any Pokémon in the list to open a detail screen with more information 
about that Pokémon.

The detail screen displays the selected Pokémon's sprite, ID number, height, weight, types, and 
base stats. 

## What I Built

### ViewModel and State Management

The app uses a `PokemonViewModel` to manage the app's data and UI state. The ViewModel is 
responsible for loading the Pokémon list, loading the details for a selected Pokémon, tracking 
whether the app is loading, and storing error messages if something goes wrong.

The UI observes the ViewModel's state using `StateFlow`. This keeps the data and logic separate from 
the composable screens.

### LazyList

The main screen uses a `LazyColumn` to display the Pokémon returned from the API. Each Pokémon is 
displayed in its own row. The rows include the Pokémon's sprite preview, number, name, and a 
short message telling the user they can tap for details.

Using `LazyColumn` allows the app to display a scrollable list efficiently instead of loading 
every row as a regular column.

### Navigation with Arguments

The app uses Jetpack Compose Navigation to move between two screens: the Pokémon list screen and 
the Pokémon detail screen.

When the user taps a Pokémon, the app passes the selected Pokémon's name through the navigation 
route. The detail screen receives that name and uses it to load and display the correct Pokémon. 
Back navigation returns the user to the list screen.

### REST API

The app uses Ktor to connect to the PokeAPI. The app makes a network request to load the list of 
Pokémon and another request to load details for the selected Pokémon.

Kotlin Serialization is used to convert the JSON response from the API into Kotlin data classes. 
The data classes model the list response, Pokémon details, sprites, types, and stats.

## Reflection

One challenge in this project was understanding how the PokeAPI response was structured. 
The list response was simple because it only included a name and URL, but the detail response 
had nested data for sprites, types, and stats.

Another thing that surprised me was how important the ViewModel was for keeping the app organized. 
At first, it seemed like the UI could just load the data directly, but separating the API logic 
into the ViewModel made the composables easier to understand.