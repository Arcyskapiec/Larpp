package pl.anoja.larpp.ui.component.card.placeholderUser

import pl.anoja.larpp.ui.global.database.record.*

class Model {
    private val user: User = getUser(0) //ID NUMBER IS A PLACEHOLDER

    val id: Int
        get() = user.id

    val username: String
        get() = user.username as String

    val email: String
        get() = user.email as String
}