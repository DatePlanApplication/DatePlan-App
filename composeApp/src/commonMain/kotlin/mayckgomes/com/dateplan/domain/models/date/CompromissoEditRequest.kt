package mayckgomes.com.dateplan.domain.models.date

import kotlinx.serialization.Serializable

@Serializable
data class CompromissoEditRequest(
    val id: Int,
    val token: String,
    val data: String,
    val hora: String,
    val lugar: String,
    val titulo: String,
    val descricao: String,
    val idAutor: Int,
    val idIcone: Int,
    val idRelacionamento: Int
)