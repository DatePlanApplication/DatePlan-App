package mayckgomes.com.dateplan.domain.models.auth.login

import kotlinx.serialization.Serializable

@Serializable
data class UserAutoLoginRequest(

    val accessToken: String,
    val refreshToken: String

)
