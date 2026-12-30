package com.anoja.models

import kotlinx.serialization.Serializable

object NetComunication {
    object UserById {
        @Serializable
        data class Request(
            val id: Int
        )

        @Serializable
        data class Response(
            val id: Int,
            val email: String,
            val username: String,
            val password: String
        )
    }
}