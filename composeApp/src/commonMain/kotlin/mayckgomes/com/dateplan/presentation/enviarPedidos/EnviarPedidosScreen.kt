package mayckgomes.com.dateplan.presentation.enviarPedidos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import mayckgomes.com.dateplan.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.components.styledComponents.StyledTextfield
import mayckgomes.com.dateplan.domain.models.pedidos.PedidoRequestResult
import mayckgomes.com.dateplan.theme.theme.AppTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun EnviarPedidosScreen() {

    val viewmodel: EnviarPedidosViewmodel = koinViewModel()

    val id by viewmodel.id.collectAsStateWithLifecycle()
    val isLoading by viewmodel.isLoading.collectAsStateWithLifecycle()

    val showConflitAlert by viewmodel.showConflitAlert.collectAsStateWithLifecycle()
    val showSucessAlert by viewmodel.showSucessAlert.collectAsStateWithLifecycle()

    val resultado by viewmodel.resultado.collectAsStateWithLifecycle()

    AppTheme{

        if (isLoading){

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ){
                CircularProgressIndicator()
            }

        } else {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {

                Text(
                    text = "Enviar um convite",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.size(25.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = "ID do usuario",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Spacer(Modifier.size(25.dp))

                    StyledTextfield(
                        value = id,
                        onValueChange = {viewmodel.idUpdate(it.uppercase())},
                        label = "Insira o ID"
                    )


                }

                if (showConflitAlert){

                    viewmodel.changeShowSucessAlert(false)

                    Spacer(Modifier.size(12.dp))

                    Text(
                        text = "Você não pode enviar um pedido a si mesmo.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )

                    Spacer(Modifier.size(12.dp))

                }

                if (showSucessAlert){

                    viewmodel.changeShowConflitAlert(false)

                    Spacer(Modifier.size(12.dp))

                    Text(
                        text = "Pedido enviado!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )

                    Spacer(Modifier.size(12.dp))

                }

                when{

                    resultado == PedidoRequestResult.None -> {

                    }

                    resultado == PedidoRequestResult.Sucess -> {

                        viewmodel.changeShowConflitAlert(false)
                        viewmodel.clearId()
                        viewmodel.clearResults()

                        Spacer(Modifier.size(12.dp))

                        Text(
                            text = "Pedido enviado com sucesso!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(Modifier.size(12.dp))
                    }

                    resultado == PedidoRequestResult.Fail -> {

                        Spacer(Modifier.size(12.dp))

                        Text(
                            text = "Ocorreu um erro, Tente novamente mais tarde.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(Modifier.size(12.dp))
                    }

                    resultado == PedidoRequestResult.Conflict -> {

                        Spacer(Modifier.size(12.dp))

                        Text(
                            text = "Este usuario ja está em um relacionamento.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(Modifier.size(12.dp))

                    }

                    resultado == PedidoRequestResult.Offline -> {

                        Spacer(Modifier.size(12.dp))

                        Text(
                            text = "Não foi possivel concluir essa operação sem internet.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(Modifier.size(12.dp))

                    }

                }

                Spacer(Modifier.size(25.dp))

                StyledButton(
                    onClick = {

                        viewmodel.enviarPedido()

                    },
                    conteinerColor = MaterialTheme.colorScheme.primary
                ){
                    Text(
                        text = "Enviar pedido",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.background
                    )
                }

            }

        }


    }

}