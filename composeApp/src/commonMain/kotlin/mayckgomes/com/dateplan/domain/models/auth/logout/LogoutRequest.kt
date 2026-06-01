package mayckgomes.com.dateplan.domain.models.auth.logout

import kotlinx.serialization.Serializable

@Serializable
data class LogoutRequest(

    val accessToken: String,
    val refreshToken: String

)
