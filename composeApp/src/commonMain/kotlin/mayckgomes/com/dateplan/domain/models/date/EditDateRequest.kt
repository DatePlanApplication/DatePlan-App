package mayckgomes.com.dateplan.domain.models.date

import kotlinx.serialization.Serializable

@Serializable
data class EditDateRequest(
    val id: Long,
    val date: String,
    val time: String,
    val local: String,
    val title: String,
    val description: String,
    val iconId: Long,
    val relationshipId: Long,
    val authorId: Long
)