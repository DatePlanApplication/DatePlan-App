package mayckgomes.com.dateplan.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import mayckgomes.com.dateplan.components.Icons
import mayckgomes.com.dateplan.components.ShimmerBox
import mayckgomes.com.dateplan.components.shimmerListItem.ShimmerListItem
import mayckgomes.com.dateplan.theme.theme.AppTheme
import mayckgomes.com.dateplan.user.UserClass
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun HomeScreen(){

    val viewmodel: HomeViewmodel = koinViewModel()
    val userClass: UserClass = koinInject()

    val user by userClass.actualUser.collectAsStateWithLifecycle()
    val isLoading by viewmodel.isLoading.collectAsStateWithLifecycle()

    AppTheme {

        Scaffold(
            modifier = Modifier.fillMaxSize(),

            floatingActionButton = {

                FloatingActionButton(
                    onClick = {},
                    containerColor = MaterialTheme.colorScheme.background,
                    modifier = Modifier.padding(end = 24.dp)
                ){

                    Icon(
                        imageVector = Icons.Add,
                        contentDescription = "add compromisso",
                        tint = MaterialTheme.colorScheme.primary
                    )

                }

            }

        ) { paddingValues ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
            ){

                Text(
                    text = "Compromissos",
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(Modifier.size(20.dp))


                if (user.idRelacionamento == null){

                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "Parece que você ainda não começou um relacionamento! Adicione alguem para continuar!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.size(15.dp))

                        Text(
                            text = "Vá em Perfil, no icone de + para enviar um convite",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center
                        )

                    }

                } else {

                    if (isLoading) {

                        LazyColumn(
                            Modifier.fillMaxSize()
                        ) {

                            items(6) {

                                ShimmerListItem(
                                    // modifier = Modifier.fillMaxHeight(0.20f)
                                )

                                Spacer(Modifier.size(12.dp))

                            }
                        }
                    }
                }
            }
        }
    }
}