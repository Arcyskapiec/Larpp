package pl.anoja.larpp.ui.global.databaseRecord

class User(
    val id: Int,
    val email: String? = null,
    val username: String? = null,
) {}

fun fetchUser(id: Int): User {
    //PLACEHOLDER
    return User(
        id = 0,
        email = "placeholder@gmail.com",
        username = "Placeholderowski"
    )
}