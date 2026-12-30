package com.anoja.SlavesHandlers

import kotlinx.serialization.Serializable

object UserSlave {
    val baseUrl = "http://localhost:8081/"

    object GetUserById {
        val url = "/get_user_by_id"

        @Serializable
        data class Request(val id: UInt)
        @Serializable
        data class Response(val email: String, val username: String, val password: String)
    }

}