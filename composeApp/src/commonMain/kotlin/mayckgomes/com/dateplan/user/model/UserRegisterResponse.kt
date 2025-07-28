package mayckgomes.com.dateplan.user.model

import kotlinx.serialization.Serializable

@Serializable
data class UserRegisterResponse(
    val id: Int,
    val publicId: String,
    val nome: String,
    val email: String,
    val senha: String,
    val idRelacionamento: Int?,
    val token: String,
    val plano: String
)
