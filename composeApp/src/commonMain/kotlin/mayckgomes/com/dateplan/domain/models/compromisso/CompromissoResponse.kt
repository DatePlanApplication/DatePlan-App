package mayckgomes.com.dateplan.domain.models.compromisso

import kotlinx.serialization.Serializable

@Serializable
data class CompromissoResponse(
    val id: Int,
    val data: String,
    val hora: String,
    val lugar: String,
    val titulo: String,
    val descricao: String,
    val autor: String,
    val idIcone: Int,
    val idRelacionamento: Int
)