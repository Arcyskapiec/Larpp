package pl.anoja.larpp.ui.global.database.record

import androidx.compose.runtime.MutableState
import pl.anoja.larpp.ui.global.database.request.*

class Description(
    val id: Int,
    val title: String = "",

    val text: String = ""
) {}

//lista zapytań
private enum class DescriptionQuery(val id: Int){
    GET_BY_ID(0) //TODO id poszczególnych zapytań - OBECNY TO PLACEHOLDER
}

private fun submit(state_to_update: MutableState<*>, query: DescriptionQuery, arguments: Any){
    submitRequest(
        state_to_update = state_to_update,
        table = Table.DESCRIPTION,
        query_id = query.id,
        arguments = arguments
    )
}