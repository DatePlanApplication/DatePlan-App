package mayckgomes.com.dateplan.domain.models.relationship

import kotlinx.serialization.Serializable

@Serializable
data class RelacionamentoEditInitialDay(
    val idRelacionamento: Int,
    val novaData: String
)
