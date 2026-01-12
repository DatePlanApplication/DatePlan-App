package mayckgomes.com.dateplan.domain.models.memories

data class MemoryRequest(
    val id: Int,
    val data: String,
    val lugar: String,
    val titulo: String,
    val descricao: String,
    val idIcone: Int,
    val idRelacionamento: Int
)
