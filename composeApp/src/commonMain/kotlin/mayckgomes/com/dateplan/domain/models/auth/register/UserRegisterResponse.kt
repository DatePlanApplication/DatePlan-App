package mayckgomes.com.dateplan.domain.models.auth.register

import kotlinx.serialization.Serializable

@Serializable
data class UserRegisterResponse(

    val tokens: UserRegisterTokens,
    val user: UserRegisterUser

)

@Serializable
data class UserRegisterTokens(

    val accessToken: String,
    val refreshToken: String

)

@Serializable
data class UserRegisterUser(

    val id: Long,
    val publicId: String,
    val name: String,
    val relationshipId: String,
    val plan: String,
    val acceptPolicyPrivacyVersion: Long

)