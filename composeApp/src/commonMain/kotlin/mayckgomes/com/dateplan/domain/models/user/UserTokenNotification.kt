package mayckgomes.com.dateplan.domain.models.user

import kotlinx.serialization.Serializable

@Serializable
data class UserTokenNotification(
    val id: Int,
    val token: String
)
