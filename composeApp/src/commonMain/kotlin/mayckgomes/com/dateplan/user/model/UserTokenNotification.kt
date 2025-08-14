package mayckgomes.com.dateplan.user.model

import kotlinx.serialization.Serializable

@Serializable
data class UserTokenNotification(
    val id: Int,
    val token: String
)
