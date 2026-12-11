package pl.anoja.larpp.ui.global.database.record

import java.util.Calendar

class Event(
    val id: Int,
    val name: String? = null,

    val real_location: String? = null,
    val real_date_start: Calendar? = null,
    val real_date_end: Calendar? = null,

    val inworld_location: String? = null, //PLACEHOLDER
    val inworld_date_start: Calendar? = null, //PLACEHOLDER
    val inworld_date_end: Calendar? = null, //PLACEHOLDER

    val contact_info: String? = null
) {

}