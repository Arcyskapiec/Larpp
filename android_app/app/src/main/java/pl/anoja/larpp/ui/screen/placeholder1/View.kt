package pl.anoja.larpp.ui.screen.placeholder1

import androidx.compose.runtime.*
import pl.anoja.larpp.ui.component.button.navigate.toPlaceholder2.*
import pl.anoja.larpp.ui.global.database.request.sendRequests

@Composable
fun Placeholder1Screen(){
    SideEffect { sendRequests() }
    View()
}

@Composable
private fun View(){
    NavigateToPlaceholder2ScreenButton()
}