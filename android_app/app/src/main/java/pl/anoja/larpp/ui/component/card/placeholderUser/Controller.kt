package pl.anoja.larpp.ui.component.card.placeholderUser

class Controller(
    private val model: Model
) {
    val id: Int
        get() = model.user.id

    val email: String?
        get() = model.user.email

    val username: String?
        get() = model.user.username
}