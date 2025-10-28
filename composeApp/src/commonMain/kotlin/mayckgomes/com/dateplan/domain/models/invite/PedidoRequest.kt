package mayckgomes.com.dateplan.domain.models.invite

import kotlinx.serialization.Serializable

@Serializable
data class PedidoRequest(
    val idDestino: String,
    val idRemetente: String,
    val nomeRemetente: String
)
