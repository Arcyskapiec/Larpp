package pl.anoja.Larpp

import kotlinx.serialization.Serializable

object AddUser {
    @Serializable
    data class Request(val email: String, val username: String, val password: String)
    @Serializable
    data class Response(val id: UInt)
}

object GetUserById {
    @Serializable
    data class Request(val id: UInt)
    @Serializable
    data class Response(val email: String, val username: String, val password: String)
}

object UpdateUser {
    @Serializable
    data class Request(val id: UInt, val email: String, val username: String, val password: String)
    @Serializable
    data class Response(val isOk: Boolean)
}

object DeleteUser {
    @Serializable
    data class Request(val id: UInt)
    @Serializable
    data class Response(val isOk: Boolean)
}