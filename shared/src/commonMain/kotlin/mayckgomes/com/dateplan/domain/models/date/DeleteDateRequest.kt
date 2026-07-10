package mayckgomes.com.dateplan.domain.models.date

import kotlinx.serialization.Serializable

@Serializable
data class DeleteDateRequest(
    val dateId: Long
)
