package pl.anoja.larpp.ui.global.network

import kotlinx.serialization.Serializable

object NetComunication {

    object GetUserById {
        @Serializable
        data class Request(val id: UInt)
        @Serializable
        data class Response(
            val id: Int,
            val email: String,
            val username: String,
            val password: String
        )
    }
}