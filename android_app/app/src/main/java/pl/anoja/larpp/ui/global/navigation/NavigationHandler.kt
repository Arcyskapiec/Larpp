package pl.anoja.larpp.ui.global.navigation

import androidx.compose.runtime.*
import androidx.navigation.NavHostController
import androidx.navigation.compose.*

import pl.anoja.larpp.ui.screen.placeholder1.*
import pl.anoja.larpp.ui.screen.placeholder2.*

val local_navigation_handler = staticCompositionLocalOf<NavigationHandler> {
    error("NavigationHandler nie został zainicjalizowany")
}

class NavigationHandler(
    private val navController: NavHostController
) {
    fun navigateToPlaceholder1Screen(){
        navController.navigate("placeholder1"){
            launchSingleTop = true
        }
    }

    fun navigateToPlaceholder2Screen(){
        navController.navigate("placeholder2"){
            launchSingleTop = true
        }
    }

    fun goBack() {
        navController.popBackStack()
    }
}

@Composable
fun AppNavigation(){
    val nav_controller = rememberNavController()

    val navigator = remember(nav_controller) {
        NavigationHandler(nav_controller)
    }

    CompositionLocalProvider(
        local_navigation_handler provides navigator
    ) {
        NavHost(
            navController = nav_controller,
            startDestination = "placeholder1"
        ){
            composable("home"){
                BottomNavigationView()
            }

            composable("placeholder1"){
                Placeholder1Screen()
            }

            composable("placeholder2"){
                Placeholder2Screen()
            }
        }
    }
}