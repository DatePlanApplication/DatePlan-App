package mayckgomes.com.dateplan.user.model

import kotlinx.serialization.Serializable

@Serializable
data class UserLoginRequest(
    val email: String,
    val senha: String
)
