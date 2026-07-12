package mayckgomes.com.dateplan.presentation.screens.auth.welcome

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dateplan.shared.generated.resources.Res
import dateplan.shared.generated.resources.coracao
import dateplan.shared.generated.resources.next
import dateplan.shared.generated.resources.welcome1
import dateplan.shared.generated.resources.welcome2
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

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .systemBarsPadding()
        ) {

            val compact = maxHeight < 700.dp
            val heartSize = if (compact) 100 else 150
            val horizontalPadding = if (compact) 24.dp else 56.dp

            // BACKGROUND (decorativo)
            WelcomeBackground(heartSize = heartSize)

            // CONTENT
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = horizontalPadding, vertical = 40.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                LogoImage()

                Text(
                    text = "${stringResource(Res.string.welcome1)}\n${stringResource(Res.string.welcome2)}",
                    style = if (compact)
                        MaterialTheme.typography.bodyMedium
                    else
                        MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(vertical = 24.dp)
                )

                Button(
                    onClick = nextScreen,
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(Res.string.next),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Icon(
                            imageVector = Icons.FowardArrow,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun WelcomeBackground(
    heartSize: Int
) {
    Box(modifier = Modifier.fillMaxSize()) {

        Heart(
            size = heartSize,
            rotate = 25f,
            delay = 0,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = (0).dp, y = 60.dp)
        )

        Heart(
            size = heartSize,
            rotate = 25f,
            delay = 700,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(x = 10.dp, y = (-40).dp)
        )

        Heart(
            size = heartSize,
            rotate = -25f,
            delay = 900,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 20.dp, y = 80.dp)
        )

        Heart(
            size = heartSize,
            rotate = -25f,
            delay = 200,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = (-10).dp, y = (-60).dp)
        )
    }
}

@Composable
private fun Heart(
    modifier: Modifier = Modifier,
    rotate: Float,
    size: Int,
    delay: Int
) {
    val transition = rememberInfiniteTransition(label = "heart")

    val offsetY by transition.animateFloat(
        initialValue = 0f,
        targetValue = 20f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 2500,
                easing = LinearEasing,
                delayMillis = delay
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "offsetY"
    )

    Image(
        bitmap = imageResource(Res.drawable.coracao),
        contentDescription = null,
        modifier = modifier
            .size(size.dp)
            .offset(y = offsetY.dp)
            .rotate(rotate)
    )
}

@Composable
fun WelcomePreview() {
    WelcomeScreen(nextScreen = {})
}
