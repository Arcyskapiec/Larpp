package pl.anoja.larpp.ui.global.database.record

import android.graphics.Bitmap

class Character(
    val id: Int,
    val name: String? = null,

    val fullname: String? = null,
    val profile_picture: Bitmap? = null,

    val contact_info: String? = null
) {
}