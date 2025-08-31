package mayckgomes.com.dateplan.domain.models.login

import kotlinx.serialization.Serializable

@Serializable
data class UserLoginResponse(
    val id: Int,
    val publicId: String,
    val nome: String,
    val email: String,
    val senha: String,
    val idRelacionamento: Int?,
    val token: String,
    val plano: String
)
