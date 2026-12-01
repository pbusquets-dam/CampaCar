package campacar.android

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    val message: String,
    val user: User
)