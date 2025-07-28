package mayckgomes.com.dateplan.domain.models.pedidos

import kotlinx.serialization.Serializable

@Serializable
data class PedidoRequest(
    val idDestino: String,
    val idRemetente: String,
    val nomeRemetente: String
)
