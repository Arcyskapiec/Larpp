package com.anoja


import com.anoja.SlavesHandlers.UserSlave
import com.anoja.models.NetComunication
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.*
import io.ktor.server.request.receive
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.decodeFromJsonElement
import java.net.http.HttpHeaders

fun Application.configureRouting() {

    val netClient = HttpClient(CIO) {
        install(ContentNegotiation) {
            json(Json {
                prettyPrint = true
                isLenient = true
                ignoreUnknownKeys = true
            })
        }
    }

    @Serializable
    data class User(val email: String, val username: String, val password: String)


    routing {
        post("/get_user_by_id") {
            println("[INFO, /get_user_by_id] received /user_by_id post request")
            val user_request = call.receive< NetComunication.UserById.Request>()
            println("[INFO, /get_user_by_id] request: ${Json.encodeToString(user_request)}")

            //println(Json.encodeToString(user_request))
            val userSlaveResponse: UserSlave.GetUserById.Response = netClient.post(UserSlave.baseUrl + UserSlave.GetUserById.url) {
                contentType(ContentType.Application.Json)
                setBody(UserSlave.GetUserById.Request(1u))
            }.body<UserSlave.GetUserById.Response>()

            val response: NetComunication.UserById.Response = NetComunication.UserById.Response(1, userSlaveResponse.email,
                userSlaveResponse.username, userSlaveResponse.password)

            println("[INFO, /get_user_by_id] created response")
            println("[INFO, /get_user_by_id] response: ${Json.encodeToString(response)}")
            call.respond(HttpStatusCode.OK, response)
        }
    }
}