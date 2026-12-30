package pl.anoja.larpp.ui.component.card.placeholderUser

import android.util.Log
import androidx.compose.runtime.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.decodeFromJsonElement

import pl.anoja.larpp.ui.global.database.record.*
import pl.anoja.larpp.ui.global.network.NetApi
import pl.anoja.larpp.ui.global.network.NetComunication

//TODO: ROOM

@Serializable
data class User(
    val id: Int,
    val email: String = "email",
    val username: String = "username",
)



class Model{

    private val scope = CoroutineScope(Dispatchers.IO)

    private var user by getUserById(0)//WARTOŚĆ ID TO PLACEHOLDER
    /*
    private var user by mutableStateOf(User(0, "", ""))

    init {
        scope.launch {
            user = try {
                Log.i("USER", "requesting user with id: 1")
                val response: NetComunication.GetUserById.Response =
                    NetApi.getData("/get_user_by_id",
                        NetComunication.GetUserById.Request(1u))
                Log.i("USER", "receiving " + response.toString())

                User(1, response.username, response.email)
            }
            catch (e: Exception){
                Log.e("USER", "Error from backend")
                User(0, "${e.message}", "error")

            }
        }
    }
     */

    val id: Int
        get() = user.id

    val username: String
        get() = user.username

    val email: String
        get() = user.email
}
