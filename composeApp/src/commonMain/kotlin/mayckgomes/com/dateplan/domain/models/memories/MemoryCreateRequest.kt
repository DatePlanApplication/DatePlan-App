package mayckgomes.com.dateplan.domain.models.memories

import kotlinx.serialization.Serializable

@Serializable
data class MemoryCreateRequest(
    val data: String,
    val lugar: String,
    val titulo: String,
    val descricao: String,
    val idIcone: Int,
    val idRelacionamento: Int
)