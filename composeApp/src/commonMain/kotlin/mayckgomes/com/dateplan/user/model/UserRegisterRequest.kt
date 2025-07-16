package mayckgomes.com.dateplan.user.model

import kotlinx.serialization.Serializable

@Serializable
data class UserRegisterRequest(
    val nome: String,
    val email: String,
    val senha: String
)
