package pl.anoja.larpp.ui.screen.placeholder2

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import pl.anoja.larpp.ui.component.button.navigate.toPlaceholder1.*
import pl.anoja.larpp.ui.component.card.placeholderUser.*

@Composable
fun Placeholder2Screen(){
    View()
}

@Composable
private fun View(){
    Column(){
        NavigateToPlaceholder1ScreenButton()
        PlaceholderUserCard()
    }
}