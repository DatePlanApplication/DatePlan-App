package mayckgomes.com.dateplan.domain.models.user

import kotlinx.serialization.Serializable

@Serializable
data class UpdateContract(
    val version: Long,
    val acceptedDate: String
)
