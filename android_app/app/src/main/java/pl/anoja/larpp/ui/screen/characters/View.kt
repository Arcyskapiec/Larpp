package pl.anoja.larpp.ui.screen.characters

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import pl.anoja.larpp.ui.component.card.expandable.ExpandableCard
import pl.anoja.larpp.ui.data.characterDemoCards

@Composable
// Wyświetla przewijaną listę kart postaci.
fun CharactersScreen() {
    // Lista przewija się, gdy wszystkie karty nie mieszczą się na ekranie.
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Dla każdej postaci tworzy tę samą, rozwijaną kartę.
        items(characterDemoCards(), key = { it.title }) { card ->
            ExpandableCard(
                title = card.title,
                details = card.details
            )
        }
    }
}
