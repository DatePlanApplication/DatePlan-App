package mayckgomes.com.dateplan.domain.models.login

import kotlinx.serialization.Serializable

@Serializable
data class UserAutoLoginRequest(

    val accessToken: String,
    val refreshToken: String

)
