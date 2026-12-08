package pl.anoja.larpp.ui.component.button.navigate.toPlaceholder1

import androidx.compose.material3.*
import androidx.compose.runtime.*
import pl.anoja.larpp.ui.global.navigation.local_navigation_handler

@Composable
fun NavigateToPlaceholder1ScreenButton(){
    val navigator = local_navigation_handler.current
    val controller: Controller = remember(navigator) { Controller(navigator) }

    View(controller)
}

@Composable
private fun View(controller: Controller){
    Button(
        onClick = { controller.onClick() }
    ) {
        Text(
            text = "go to placeholder1 screen"
        )
    }
}