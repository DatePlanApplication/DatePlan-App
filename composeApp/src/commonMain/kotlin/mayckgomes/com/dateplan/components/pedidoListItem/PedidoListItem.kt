package mayckgomes.com.dateplan.components.pedidoListItem

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mayckgomes.com.dateplan.components.icons.Icons
import mayckgomes.com.dateplan.components.styledComponents.StyledOutlinedButton
import mayckgomes.com.dateplan.domain.models.pedidos.PedidoListResponse
import mayckgomes.com.dateplan.theme.theme.AppTheme

@Composable
fun PedidoListItem(
    pedido: PedidoListResponse,
    onConfirm : () -> Unit,
    onDecline : () -> Unit
){

    AppTheme{

        Surface(
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
        ) {

            Row(
                modifier = Modifier.padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ){

                Text(
                    text = pedido.nomeRemetente,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.size(25.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ){


                    StyledOutlinedButton(
                        onClick = onDecline,
                        modifier = Modifier.size(70.dp),
                        conteinerColor = MaterialTheme.colorScheme.surface,
                        borderColor = MaterialTheme.colorScheme.surface
                    ){

                        Icon(
                            imageVector = Icons.Decline,
                            contentDescription = "decline",
                            tint = MaterialTheme.colorScheme.primary
                        )

                    }


                    StyledOutlinedButton(
                        modifier = Modifier.size(70.dp),
                        onClick = onConfirm,
                        borderColor = MaterialTheme.colorScheme.surface,
                        conteinerColor = MaterialTheme.colorScheme.surface
                    ){

                        Icon(
                            imageVector = Icons.Accept,
                            contentDescription = "accept",
                            tint = MaterialTheme.colorScheme.primary
                        )

                    }


                }

            }

        }
    }

}