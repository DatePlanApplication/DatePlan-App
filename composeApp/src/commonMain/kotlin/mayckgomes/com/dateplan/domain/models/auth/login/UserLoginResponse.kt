package mayckgomes.com.dateplan.domain.models.auth.login

import kotlinx.serialization.Serializable

@Serializable
data class UserLoginResponse(

    val tokens: UserLoginTokens,
    val user: UserLoginUser

)

@Serializable
data class UserLoginTokens(

    val accessToken: String,
    val refreshToken: String

)

@Serializable
data class UserLoginUser(

    val id: Long,
    val publicId: String,
    val name: String,
    val relationshipId: String,
    val plan: String,
    val acceptPolicyPrivacyVersion: Long

)
