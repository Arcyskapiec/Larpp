package pl.anoja.larpp.ui.global.database.record

import android.graphics.Bitmap
import androidx.compose.runtime.MutableState
import pl.anoja.larpp.ui.global.database.request.*

class Picture(
    val id: Int,
    val image: Bitmap? = null
) {}

//lista zapytań
private enum class PictureQuery(val id: Int){
    GET_BY_ID(0) //TODO id poszczególnych zapytań - OBECNY TO PLACEHOLDER
}

private fun submit(state_to_update: MutableState<*>, query: PictureQuery, arguments: Any){
    submitRequest(
        state_to_update = state_to_update,
        table = Table.PICTURE,
        query_id = query.id,
        arguments = arguments
    )
}