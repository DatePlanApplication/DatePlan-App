package mayckgomes.com.dateplan.domain.models.auth.googleLogin

import kotlinx.serialization.Serializable

@Serializable
data class GoogleLoginRequest(
    val id: String,
    val name: String,
    val email: String,
    val token: String
)

