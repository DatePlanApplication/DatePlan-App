package mayckgomes.com.dateplan.presentation.register

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.iconsvg
import dateplan.composeapp.generated.resources.view
import mayckgomes.com.dateplan.components.LogoImage
import mayckgomes.com.dateplan.components.StyledTextfield
import mayckgomes.com.dateplan.theme.theme.AppTheme
import org.jetbrains.compose.resources.imageResource
import org.jetbrains.compose.resources.vectorResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Preview
@Composable
fun RegisterScreen(){

    AppTheme {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(top = 40.dp)
                .padding(horizontal = 50.dp)
        ){

            LogoImage(modifier = Modifier.align(Alignment.TopCenter))
            
            Image(
                imageVector = vectorResource(Res.drawable.iconsvg),
                contentDescription = "Back",
                colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onBackground),
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .rotate(180F)
            )
            
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 40.dp)

            ) {

                Spacer(Modifier.size(40.dp))

                Text(
                    text = "Cadastre-se",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.height(67.dp))

                Text(
                    text = "Email",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.align(Alignment.Start),
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.height(15.dp))

                StyledTextfield(
                    value = "",
                    onValueChange = { "" },
                    label = "Digite seu email..."
                )

                Spacer(Modifier.height(30.dp))

                Text(
                    text = "Senha",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.align(Alignment.Start),
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.height(15.dp))

                StyledTextfield(
                    value = "",
                    onValueChange = { "" },
                    label = "Digite sua senha...",
                    trailingIcon = {
                        Image(
                            bitmap = imageResource(Res.drawable.view),
                            contentDescription = null,
                            modifier = Modifier.size(24.dp)
                        )
                    },
                    visualTransformation = VisualTransformation.None
                )

                Spacer(Modifier.height(20.dp))

                Text(
                    text = "Confirme a Senha",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.align(Alignment.Start),
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.height(15.dp))

                StyledTextfield(
                    value = "",
                    onValueChange = { "" },
                    label = "Confirme sua senha...",
                    trailingIcon = {
                        Image(
                            bitmap = imageResource(Res.drawable.view),
                            contentDescription = null,
                            modifier = Modifier.size(24.dp)
                        )
                    },
                    visualTransformation = VisualTransformation.None
                )

                Spacer(Modifier.height(20.dp))

                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(55.dp)
                ) {

                    Text(
                        text = "Entrar",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.background
                    )

                }


            }
        }
    }


}