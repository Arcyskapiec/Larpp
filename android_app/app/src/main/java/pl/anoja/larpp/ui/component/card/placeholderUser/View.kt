package pl.anoja.larpp.ui.component.card.placeholderUser

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.retain.*
import androidx.compose.ui.tooling.preview.*

@Composable
fun PlaceholderUserCard(){
    val model: Model = retain { Model() }
    val controller: Controller = remember { Controller(model) }

    View(controller)
}

@Composable
private fun View(controller: Controller){
    Column(){
        Text(
            text = controller.username
        )
        Text(
            text = controller.email
        )
        Text(
            text = "id: " + controller.id.toString()
        )
    }
}

@Preview
@Composable
private fun Preview(){
    PlaceholderUserCard()
}