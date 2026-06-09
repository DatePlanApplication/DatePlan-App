package mayckgomes.com.dateplan.domain.models.auth.login

import kotlinx.serialization.Serializable

@Serializable
data class UserAutoLoginResponse(

    val tokens: UserAutoLoginTokens,
    val user: UserAutoLoginUser

)

@Serializable
data class UserAutoLoginTokens(

    val accessToken: String,
    val refreshToken: String

)

@Serializable
data class UserAutoLoginUser(

    val id: Long,
    val publicId: String,
    val name: String,
    val relationshipId: String,
    val plan: String,
    val acceptPolicyPrivacyVersion: Long

)