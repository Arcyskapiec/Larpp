package pl.anoja.larpp.ui.component.card.placeholderUser

import androidx.compose.runtime.*

import pl.anoja.larpp.ui.global.database.record.*

class Model{
    private var user by getUserById(0)//WARTOŚĆ ID TO PLACEHOLDER

    val id: Int
        get() = user.id

    val username: String
        get() = user.username

    val email: String
        get() = user.email
}