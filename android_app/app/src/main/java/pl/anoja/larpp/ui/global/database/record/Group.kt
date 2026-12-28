package pl.anoja.larpp.ui.global.database.record

import androidx.compose.runtime.MutableState
import pl.anoja.larpp.ui.global.database.request.*

class Group(
    val id: Int,
    val name: String = "",

    val full_name: String = "",

    val contact_info: String = ""
) {}

//lista zapytań
private enum class GroupQuery(val id: Int){
    GET_BY_ID(0) //TODO id poszczególnych zapytań - OBECNY TO PLACEHOLDER
}

private fun submit(state_to_update: MutableState<*>, query: GroupQuery, arguments: Any){
    submitRequest(
        state_to_update = state_to_update,
        table = Table.GROUP,
        query_id = query.id,
        arguments = arguments
    )
}