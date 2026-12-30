package pl.anoja.larpp.ui.global.network

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import pl.anoja.larpp.ui.component.card.placeholderUser.User
import pl.anoja.larpp.ui.global.network.NetworkModule.base_url
import pl.anoja.larpp.ui.global.network.NetworkModule.net_client


object NetApi {
    suspend inline fun<reified T, reified ReturnType> getData(url: String, request: T): ReturnType {
        return  net_client.post(base_url + url) {
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body<ReturnType>()
    }
}
