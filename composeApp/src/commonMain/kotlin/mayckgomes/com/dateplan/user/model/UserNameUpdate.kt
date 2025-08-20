package mayckgomes.com.dateplan.user.model

import kotlinx.serialization.Serializable

@Serializable
data class UserNameUpdate(
    val id: Int,
    val nome: String
)