package mayckgomes.com.dateplan.domain.models.user

import kotlinx.serialization.Serializable

@Serializable
data class UserPasswordUpdate(
    val newPassword: String,
    val refreshToken: String
)
