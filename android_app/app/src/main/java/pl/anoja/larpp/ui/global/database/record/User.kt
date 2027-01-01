package pl.anoja.larpp.ui.global.database.record

import androidx.compose.runtime.*
import kotlinx.serialization.Serializable
import pl.anoja.larpp.ui.global.database.request.*

@Serializable
class User(
    override val id: Int,
    val email: String = "email",
    val username: String = "username",
) : Record() {}

//lista zapytań
private enum class UserQuery(val id: Int){
    GET_BY_ID(0) //TODO id poszczególnych zapytań - OBECNY TO PLACEHOLDER
}

private fun submit(state_to_update: MutableState<*>, query: UserQuery, arguments: Any){
    submitRequest(
        state_to_update = state_to_update,
        table = Table.USER,
        query_id = query.id,
        arguments = arguments
        )
}

fun getUserById(id: Int): MutableState<User> {
    val state = mutableStateOf(User(id = 0))

    submit(state, UserQuery.GET_BY_ID, id)
    return state
}