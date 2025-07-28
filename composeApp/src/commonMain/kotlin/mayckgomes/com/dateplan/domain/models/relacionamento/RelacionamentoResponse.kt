package mayckgomes.com.dateplan.domain.models.relacionamento

import kotlinx.serialization.Serializable

@Serializable
data class RelacionamentoResponse(
    val idUser1: String,
    val nomeUser1: String,
    val idUser2: String,
    val nomeUser2: String
)