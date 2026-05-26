package mayckgomes.com.dateplan.domain.models.relationship

import kotlinx.serialization.Serializable

@Serializable
data class RelationshipResponse(
    val id: Long,
    val userId1: Long,
    val nameUser1: String,
    val userId2: Long,
    val nameUser2: String,
    val initialDay: String
)