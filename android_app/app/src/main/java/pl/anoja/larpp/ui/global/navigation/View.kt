package pl.anoja.larpp.ui.global.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Group
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import pl.anoja.larpp.ui.screen.characters.CharactersScreen
import pl.anoja.larpp.ui.screen.events.EventsScreen
import pl.anoja.larpp.ui.screen.groups.GroupsScreen
import pl.anoja.larpp.ui.screen.home.HomeScreen
import pl.anoja.larpp.ui.screen.settings.SettingsScreen

// Dane jednej pozycji paska nawigacji.
private data class BottomDestination(
    val label: String,
    val icon: ImageVector
)

@Composable
// Pokazuje pasek nawigacji i wybrany ekran.
fun BottomNavigationView() {
    // Kolejność elementów odpowiada numerom używanym niżej przy wyborze ekranu.
    val destinations = listOf(
        BottomDestination("Characters", Icons.Filled.Person),
        BottomDestination("Events", Icons.Filled.Event),
        BottomDestination("Home", Icons.Filled.Home),
        BottomDestination("Groups", Icons.Filled.Group),
        BottomDestination("Settings", Icons.Filled.Settings)
    )
    // Numer 2 oznacza Home, czyli trzeci element listy.
    var selectedIndex by remember { mutableStateOf(2) }

    Scaffold(
        bottomBar = {
            // Kliknięcie pozycji wybiera ją i pokazuje przypisany ekran.
            NavigationBar {
                destinations.forEachIndexed { index, destination ->
                    NavigationBarItem(
                        selected = selectedIndex == index,
                        onClick = { selectedIndex = index },
                        icon = {
                            Icon(
                                imageVector = destination.icon,
                                contentDescription = destination.label
                            )
                        },
                        label = { Text(destination.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        androidx.compose.foundation.layout.Box(
            modifier = Modifier.padding(innerPadding)
        ) {
            when (selectedIndex) {
                0 -> CharactersScreen()
                1 -> EventsScreen()
                2 -> HomeScreen()
                3 -> GroupsScreen()
                4 -> SettingsScreen()
            }
        }
    }
}
