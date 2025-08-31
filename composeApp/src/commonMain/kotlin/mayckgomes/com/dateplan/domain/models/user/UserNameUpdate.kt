package mayckgomes.com.dateplan.domain.models.user

import kotlinx.serialization.Serializable

@Serializable
data class UserNameUpdate(
    val id: Int,
    val nome: String
)