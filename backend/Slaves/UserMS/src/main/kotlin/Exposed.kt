package pl.anoja.Larpp

import io.ktor.http.HttpStatusCode
import io.ktor.server.application.*
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.put
import io.ktor.server.routing.routing
import kotlinx.serialization.json.Json
import org.jetbrains.exposed.v1.r2dbc.R2dbcDatabase

//TODO: Dynamic port changing
//TODO: Port url to NetworkComunication.kt as part of objects!!!
//TODO: Try catch for database and post requests

suspend fun Application.configureExposed() {
    val database = R2dbcDatabase.connect(
        url = "r2dbc:h2:file:///./h2",
        user = "root",
        password = "",
    )
    val userService = UserService(database).also {
        it.createSchema()
    }

    routing {
        //Add user to database
        post("/add_user") {
            println("[INFO, /add_user] received post request");
            val request: AddUser.Request = call.receive<AddUser.Request>()
            println("[INFO, /add_user] request: ${Json.encodeToString(request)}");

            val id: UInt = userService.create(User(request.email, request.username, request.password))

            println("[INFO, /add_user] created response")
            println("[INFO, /add_user] id: ${id}")
            call.respond(HttpStatusCode.Created, AddUser.Response(id))
        }

        post("/get_user_by_id") {
            println("[INFO, /get_user_by_id] received post request")
            val id: UInt = call.receive<GetUserById.Request>().id
            println("[INFO, /get_user_by_id] id: ${id}")

            val user: User = userService.read(id) ?: User("error", "error", "error");
            val response: GetUserById.Response = GetUserById.Response(user.email, user.username, user.password)

            println("[INFO, /get_user_by_id] created response")
            println("[INFO, /get_user_by_id] user: ${Json.encodeToString(response)}")
            call.respond(HttpStatusCode.OK, response)

        }

        post("/update_user") {
            println("[INFO, /update_user] received post request")
            val request: UpdateUser.Request = call.receive<UpdateUser.Request>()
            println("[INFO, /update_user] request: ${Json.encodeToString(request)}")

            val isOk: Boolean = userService.updateUser(request.id, User(request.email, request.username, request.password))

            println("[INFO, /update_user] created response ")
            println("[INFO, /update_user] is Ok: ${isOk}")
            call.respond(HttpStatusCode.OK, UpdateUser.Response(isOk));
        }

        post("/delete_user") {
            println("[INFO, /delete_user] received post request")
            val request: DeleteUser.Request = call.receive<DeleteUser.Request>()
            println("[INFO, /delete_user] request: ${Json.encodeToString(request)}")

            val isOk = userService.deleteUser(request.id)

            println("[INFO, /update_user] created response ")
            println("[INFO, /update_user] is Ok: ${isOk}")
            call.respond(HttpStatusCode.OK, UpdateUser.Response(isOk));
        }


    }
}

