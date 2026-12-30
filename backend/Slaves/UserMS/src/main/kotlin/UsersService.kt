package pl.anoja.Larpp

import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.singleOrNull
import kotlinx.serialization.Serializable
import org.jetbrains.exposed.v1.core.*
import org.jetbrains.exposed.v1.core.dao.id.UIntIdTable
import org.jetbrains.exposed.v1.r2dbc.*
import org.jetbrains.exposed.v1.r2dbc.transactions.suspendTransaction
import org.jetbrains.exposed.v1.r2dbc.R2dbcDatabase

@Serializable
data class User(val email: String, val username: String, val password: String)

const val VARCHAR_SIZE_TEMP: Int = 64;

class UserService(val database: R2dbcDatabase) {

    object Users : UIntIdTable() {
        val email: Column<String> = varchar("email", length = VARCHAR_SIZE_TEMP)
        val username: Column<String> = varchar("username", length = VARCHAR_SIZE_TEMP)
        val password: Column<String> = varchar("password", length = VARCHAR_SIZE_TEMP)

    }

    suspend fun createSchema() {
        suspendTransaction(database) {
            SchemaUtils.create(Users)
        }
    }

    suspend fun create(user: User): UInt = suspendTransaction(database) {
        val newRecord = Users.insert {
            it[email] = user.email
            it[username] = user.username
            it[password] = user.password
        }
        newRecord[Users.id].value
    }

    suspend fun read(id: UInt): User? {
        return suspendTransaction(database) {
            Users.selectAll()
                .where { Users.id eq id }
                .map { User(it[Users.email], it[Users.username], it[Users.password]) }
                .singleOrNull()
        }
    }

    suspend fun updateUser(id: UInt, user: User): Boolean {
        val rowsAffected: Int = suspendTransaction(database) {
            Users.update({ Users.id eq id }) {
                it[email] = user.email
                it[username] = user.username
                it[password] = user.password
            }
        }

        var isOk = true
        if (rowsAffected != 1) {
            println("[ERROR, /update_user], rows affected: ${rowsAffected} != 1")
            isOk = false
        }

        return isOk
    }

    suspend fun deleteUser(id: UInt): Boolean {
        val rowsAffected: Int = suspendTransaction(database) {
            Users.deleteWhere { Users.id.eq(id) }
        }

        var isOk = true
        if (rowsAffected != 1) {
            println("[ERROR, /update_user], rows affected: ${rowsAffected} != 1")
            isOk = false
        }

        return isOk
    }
}



