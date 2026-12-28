package pl.anoja.larpp.ui.screen.placeholder2

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import pl.anoja.larpp.ui.component.button.navigate.toPlaceholder1.*
import pl.anoja.larpp.ui.component.card.placeholderUser.*
import pl.anoja.larpp.ui.global.database.request.sendRequests

@Composable
fun Placeholder2Screen(){
    SideEffect { sendRequests() }
    View()
}

@Composable
private fun View(){
    Column(){
        NavigateToPlaceholder1ScreenButton()
        PlaceholderUserCard()
    }
}