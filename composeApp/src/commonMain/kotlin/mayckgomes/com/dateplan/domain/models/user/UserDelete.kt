package mayckgomes.com.dateplan.domain.models.user

import kotlinx.serialization.Serializable

@Serializable
data class UserDeleteRequest(
    val id: Int,
    val token: String
)