package mayckgomes.com.dateplan.presentation.welcome

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.coracao
import dateplan.composeapp.generated.resources.next
import dateplan.composeapp.generated.resources.welcome1
import dateplan.composeapp.generated.resources.welcome2
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.presentation.components.LogoImage
import mayckgomes.com.dateplan.presentation.components.icons.Icons
import org.jetbrains.compose.resources.imageResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun WelcomeScreen(
    nextScreen: () -> Unit
) {

    AppTheme {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .systemBarsPadding()

        ) {

            // logo ,texto e botão
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 56.dp, vertical = 40.dp)
            ) {

                LogoImage(modifier = Modifier.align(Alignment.TopCenter))

                Text(
                    text = "${stringResource(Res.string.welcome1)}\n${stringResource(Res.string.welcome2)}",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.align(Alignment.Center)
                )

                ExtendedFloatingActionButton(
                    onClick = { nextScreen() },
                    modifier = Modifier.align(Alignment.BottomEnd),
                    containerColor = MaterialTheme.colorScheme.background
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {


                        Text(
                            text = stringResource(Res.string.next),
                            color = MaterialTheme.colorScheme.primary
                        )

                        Icon(
                            imageVector = Icons.FowardArrow,
                            contentDescription = "avançar",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }

                }

            }

            // corações esquerda
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 26.dp, end = 26.dp, top = 150.dp, bottom = 20.dp)
            ) {

                Image(
                    bitmap = imageResource(Res.drawable.coracao),
                    contentDescription = "coração",
                    modifier = Modifier
                        .size(150.dp)
                        .rotate(25F)
                )

                Image(
                    bitmap = imageResource(Res.drawable.coracao),
                    contentDescription = "coração",
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .size(150.dp)
                        .rotate(25F)
                )

            }

            // corações direita
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 26.dp, end = 26.dp, top = 210.dp, bottom = 100.dp)
            ) {

                Image(
                    bitmap = imageResource(Res.drawable.coracao),
                    contentDescription = "coração",
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(150.dp)
                        .rotate(-25F)
                )

                Image(
                    bitmap = imageResource(Res.drawable.coracao),
                    contentDescription = "coração",
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(150.dp)
                        .rotate(-25F)
                )

            }

        }
    }
}

@Preview()
@Composable
fun WelcomePreview() {
    WelcomeScreen(nextScreen = {})
}
