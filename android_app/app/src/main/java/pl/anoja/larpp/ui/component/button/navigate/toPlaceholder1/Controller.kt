package pl.anoja.larpp.ui.component.button.navigate.toPlaceholder1

import pl.anoja.larpp.ui.global.navigation.NavigationHandler

class Controller (
    private val navigator: NavigationHandler
) {
    fun onClick(){
        navigator.navigateToPlaceholder1Screen()
    }
}