package mayckgomes.com.dateplan.domain.models.auth

import kotlinx.serialization.Serializable

@Serializable
data class UserAuthResponse(

    val tokens: UserAuthTokens,
    val user: UserAuthData

)

@Serializable
data class UserAuthTokens(

    val accessToken: String,
    val refreshToken: String

)

@Serializable
data class UserAuthData(

    val id: Long,
    val publicId: String,
    val name: String,
    val relationshipId: Long?,
    val plan: String,
    val acceptPolicyPrivacyVersion: Long,
    val acceptTermsOfUseVersion: Long

)
