package mayckgomes.com.dateplan.domain.useCases.pedidos

import mayckgomes.com.dateplan.data.api.pedidos.ApiPedidos
import mayckgomes.com.dateplan.domain.models.pedidos.PedidoListResponse
import mayckgomes.com.dateplan.user.UserClass

class GetPedidos(
    private val api: ApiPedidos,
    private val userClass: UserClass
) {

    suspend fun pegarPedidos(): List<PedidoListResponse>? {

        return api.pegarPedidos(
            publicId = userClass.actualUser.value.publicId!!,
            token = userClass.actualUser.value.token!!
        )

    }

}