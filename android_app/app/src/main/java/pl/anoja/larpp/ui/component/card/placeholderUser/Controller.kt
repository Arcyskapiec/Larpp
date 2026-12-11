package pl.anoja.larpp.ui.component.card.placeholderUser

class Controller(
    private val model: Model
) {
    val id: Int
        get() = model.id

    val email: String
        get() = model.email

    val username: String
        get() = model.username
}