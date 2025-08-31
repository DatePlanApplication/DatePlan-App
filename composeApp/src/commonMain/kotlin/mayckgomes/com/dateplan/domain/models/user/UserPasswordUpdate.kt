package mayckgomes.com.dateplan.domain.models.user

import kotlinx.serialization.Serializable

@Serializable
data class UserPasswordUpdate(
    val id: Int,
    val senha: String
)
