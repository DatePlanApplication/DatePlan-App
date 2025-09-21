package mayckgomes.com.dateplan.domain.models.compromisso

import kotlinx.serialization.Serializable

@Serializable
data class compromissoDeleteRequest(
    val id: Int,
    val token: String,
    val idRelacionamento: Int,
    val idAutor: Int
)
