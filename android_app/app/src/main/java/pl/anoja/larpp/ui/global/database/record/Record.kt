package pl.anoja.larpp.ui.global.database.record

import kotlinx.serialization.Serializable

@Serializable
sealed class Record {
    abstract val id: Int
}