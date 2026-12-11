package pl.anoja.larpp.ui.global.database.record

class User(
    val id: Int,
    val email: String? = null,
    val username: String? = null,
) {}

fun getUser(id: Int): User {
    //PLACEHOLDER
    return User(
        id = 0,
        email = "placeholder@gmail.com",
        username = "Placeholderowski"
    )
}