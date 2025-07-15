package mayckgomes.com.dateplan.presentation.login

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import mayckgomes.com.dateplan.components.Icons
import mayckgomes.com.dateplan.components.LogoImage
import mayckgomes.com.dateplan.components.StyledTextfield
import mayckgomes.com.dateplan.theme.theme.AppTheme
import org.jetbrains.compose.resources.imageResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Preview
@Composable
fun LoginScreen(
    cadastro: () -> Unit,
    login: () -> Unit
){

    AppTheme {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(40.dp)
                .systemBarsPadding()
        ) {

            LogoImage()

            Spacer(Modifier.height(40.dp))

            Text(
                text = "Faça login para continuar",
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
                onValueChange = {""},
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
                onValueChange = {""},
                label = "Digite sua senha...",
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Eye,
                        contentDescription = "visibilidade"
                    )
                },
                visualTransformation = VisualTransformation.None
            )

            Spacer(Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = "Não tem conta?",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = "Cadastre-se",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.clickable{
                        cadastro()
                    }
                )
            }

            Spacer(Modifier.height(20.dp))

            Button(
                onClick = {login()},
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp)
            ){

                Text(
                    text = "Entrar",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.background
                )

            }

            Spacer(Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(1f),
                verticalAlignment = Alignment.CenterVertically
            ){

                HorizontalDivider(
                    modifier = Modifier.weight(0.4f),
                    thickness = 2.dp,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.width(10.dp))

                Text(
                    text = "ou",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.width(10.dp))

                HorizontalDivider(
                    modifier = Modifier.weight(0.4f),
                    thickness = 2.dp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }
    }
}