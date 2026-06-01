package mayckgomes.com.dateplan.domain.models.auth.register

import kotlinx.serialization.Serializable

@Serializable
data class UserRegisterRequest(
    val name: String,
    val email: String,
    val password: String
)
