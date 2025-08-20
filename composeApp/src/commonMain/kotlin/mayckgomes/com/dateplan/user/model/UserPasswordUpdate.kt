package mayckgomes.com.dateplan.user.model

import kotlinx.serialization.Serializable

@Serializable
data class UserPasswordUpdate(
    val id: Int,
    val senha: String
)
