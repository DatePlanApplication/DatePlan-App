package mayckgomes.com.dateplan.domain.models.pedidos

import kotlinx.serialization.Serializable

@Serializable
data class PedidoListResponse(
    val id: Int,
    val idDestino: String,
    val idRemetente: String,
    val nomeRemetente: String
)
