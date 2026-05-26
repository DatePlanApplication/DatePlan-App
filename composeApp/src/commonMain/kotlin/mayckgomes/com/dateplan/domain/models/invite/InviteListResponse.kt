package mayckgomes.com.dateplan.domain.models.invite

import kotlinx.serialization.Serializable

@Serializable
data class InviteListResponse(
    val id: Long,
    val reciverId: Long,
    val reciverName: String,
    val senderId: Long,
    val senderName: String
)
