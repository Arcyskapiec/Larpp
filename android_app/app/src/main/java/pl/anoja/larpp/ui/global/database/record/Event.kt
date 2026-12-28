package pl.anoja.larpp.ui.global.database.record

import androidx.compose.runtime.MutableState
import pl.anoja.larpp.ui.global.database.request.*
import java.util.Calendar

class Event(
    val id: Int,
    val name: String = "",

    val real_location: String = "", //PLACEHOLDER
    val real_date_start: Calendar? = null, //PLACEHOLDER
    val real_date_end: Calendar? = null, //PLACEHOLDER

    val inworld_location: String = "", //PLACEHOLDER
    val inworld_date_start: Calendar? = null, //PLACEHOLDER
    val inworld_date_end: Calendar? = null, //PLACEHOLDER

    val contact_info: String = ""
) {}

//lista zapytań
private enum class EventQuery(val id: Int){
    GET_BY_ID(0) //TODO id poszczególnych zapytań - OBECNY TO PLACEHOLDER
}

private fun submit(state_to_update: MutableState<*>, query: EventQuery, arguments: Any){
    submitRequest(
        state_to_update = state_to_update,
        table = Table.EVENT,
        query_id = query.id,
        arguments = arguments
    )
}