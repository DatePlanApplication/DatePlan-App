package mayckgomes.com.dateplan.domain.models.user

import kotlinx.serialization.Serializable

@Serializable
data class UserDeleteRequest(
    val id: Long,
    val refreshToken: String
)