package mayckgomes.com.dateplan.presentation.relationship

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.home_no_relationship_msg1
import dateplan.composeapp.generated.resources.relationship
import mayckgomes.com.dateplan.components.ads.AdsBanner
import mayckgomes.com.dateplan.theme.theme.AppTheme
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Preview(showBackground = true)
@Composable
fun RelationshipScreen() {

    val viewmodel: RelationshipViewmodel = koinViewModel()

    val user by viewmodel.user.collectAsStateWithLifecycle()
    val isConnected by viewmodel.isConnected.collectAsStateWithLifecycle()

    val daysTogether = viewmodel.daysTogether
    val dayOne = viewmodel.dayOne


    AppTheme {

        if (user.idRelacionamento != null){

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
                    .padding(top = if (user.plano == "gratis") 0.dp else 40.dp )
            ) {

                if (user.plano == "gratis" && isConnected){
                    AdsBanner(
                        idAndroid = "ca-app-pub-3940256099942544/6300978111",
                        idIos = null
                    )
                    Spacer(Modifier.height(10.dp))
                }

                Text(
                    text = stringResource(Res.string.relationship),
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(Modifier.size(20.dp))

                // box com foto e titulo
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.3f),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground),
                    color = MaterialTheme.colorScheme.background
                ){

                    Box(
                        modifier = Modifier
                            .fillMaxSize(1f)
                            .padding(12.dp),
                        contentAlignment = Alignment.BottomStart,
                    ) {

                        Text(viewmodel.titulo)

                    }

                }

                // row de dias juntos e data inicial

                Spacer(Modifier.size(20.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.3f),
                    horizontalArrangement = Arrangement.spacedBy(1.dp)
                ) {

                    Surface(
                        modifier = Modifier
                            .weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
                        color = MaterialTheme.colorScheme.background
                    ){

                        Box(
                            modifier = Modifier
                                .fillMaxSize(1f)
                                .padding(12.dp),
                        ) {

                            Column(
                                modifier = Modifier.fillMaxSize(1f),
                            ) {

                                Text("Dias juntos")

                                Spacer(Modifier.size(10.dp))

                                Text(daysTogether.toString())

                            }

                        }

                    }


                    Spacer(Modifier.size(20.dp))


                    Surface(
                        modifier = Modifier
                            .weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
                        color = MaterialTheme.colorScheme.background
                    ){

                        Box(
                            modifier = Modifier
                                .fillMaxSize(1f)
                                .padding(12.dp),
                            contentAlignment = Alignment.BottomStart,
                        ) {

                            Column(
                                modifier = Modifier.fillMaxSize(1f),
                            ) {

                                Text("Dia inicial")

                                Spacer(Modifier.size(10.dp))

                                Text(dayOne)

                            }

                        }

                    }

                }


            }

        } else {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ){

                Column(
                    Modifier.fillMaxWidth()
                ){

                    Text(
                        text = stringResource(Res.string.home_no_relationship_msg1),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center
                    )

                }

            }

        }

    }

}