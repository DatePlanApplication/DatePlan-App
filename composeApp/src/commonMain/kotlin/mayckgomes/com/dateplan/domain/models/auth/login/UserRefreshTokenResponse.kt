package mayckgomes.com.dateplan.domain.models.auth.login

import kotlinx.serialization.Serializable

@Serializable
data class UserRefreshTokenResponse(

    val accessToken: String,
    val refreshToken: String

)
