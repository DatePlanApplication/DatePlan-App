package mayckgomes.com.dateplan.domain.models.register

import kotlinx.serialization.Serializable

@Serializable
data class UserRegisterRequest(
    val nome: String,
    val email: String,
    val senha: String
)
