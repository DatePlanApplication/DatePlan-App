package mayckgomes.com.dateplan.domain.models.invite

import kotlinx.serialization.Serializable

@Serializable
data class AcceptInviteResponse(

    val relationshipId: Long,
    val accessToken: String

)
