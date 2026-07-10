package mayckgomes.com.dateplan.domain.models.invite

import kotlinx.serialization.Serializable

@Serializable
data class DeclineInviteRequest(

    val inviteId: Long

)
