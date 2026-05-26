package mayckgomes.com.dateplan.domain.models.memories

import kotlinx.serialization.Serializable

@Serializable
data class MemoryCreateRequest(
    val date: String,
    val local: String,
    val title: String,
    val description: String,
    val iconId: Long,
    val relationshipId: Long,
    val authorId: Long
)