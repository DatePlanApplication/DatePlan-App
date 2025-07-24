package mayckgomes.com.dateplan.domain.models.relacionamento

import kotlinx.serialization.Serializable

@Serializable
data class RelacionamentoResponse(
    val idUser1: Int,
    val nomeUser1: String,
    val idUser2: Int,
    val nomeUser2: String
)