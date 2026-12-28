package pl.anoja.larpp.ui.global.database.record

import androidx.compose.runtime.MutableState
import pl.anoja.larpp.ui.global.database.request.*

class Role(
    val id: Int,
    val name: String = ""
) {}

//lista zapytań
private enum class RoleQuery(val id: Int){
    GET_BY_ID(0) //TODO id poszczególnych zapytań - OBECNY TO PLACEHOLDER
}

private fun submit(state_to_update: MutableState<*>, query: RoleQuery, arguments: Any){
    submitRequest(
        state_to_update = state_to_update,
        table = Table.ROLE,
        query_id = query.id,
        arguments = arguments
    )
}