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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.components.Icons.Icons
import mayckgomes.com.dateplan.components.LogoImage
import mayckgomes.com.dateplan.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.components.styledComponents.StyledTextfield
import mayckgomes.com.dateplan.domain.models.login.isFail
import mayckgomes.com.dateplan.domain.models.login.isNotFound
import mayckgomes.com.dateplan.domain.models.login.isSucess
import mayckgomes.com.dateplan.theme.theme.AppTheme
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun LoginScreen(
    cadastro: () -> Unit,
    login: () -> Unit
){

    val viewmodel: LoginViewmodel = koinViewModel()

    val email by viewmodel.email.collectAsStateWithLifecycle()
    val senha by viewmodel.senha.collectAsStateWithLifecycle()
    val isLoading by viewmodel.isLoading.collectAsStateWithLifecycle()

    val resultadoRequest by viewmodel.resultadoRequest.collectAsStateWithLifecycle()

    //neste caso usa-se remember pois, se usado o stateFlow, haverá problemas de sincronização
    var isValid by remember { mutableStateOf(true) }
    var isEmpty by remember { mutableStateOf(false) }

    val show by viewmodel.show.collectAsStateWithLifecycle()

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
                value = email,
                onValueChange = {viewmodel.emailChange(it)},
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
                value = senha,
                onValueChange = {viewmodel.senhaChange(it)},
                label = "Digite sua senha...",
                trailingIcon = {

                    IconButton(onClick = {viewmodel.showChange()}){

                        Icon(
                            imageVector = Icons.Eye,
                            contentDescription = "visibilidade"
                        )

                    }

                },
                visualTransformation = if(show) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation('*')
                }
            )

            Spacer(Modifier.height(20.dp))

            Text(
                text = "Esqueci minha senha",
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.align(Alignment.End)
            )

            Spacer(Modifier.height(20.dp))

            when{
                isEmpty -> {

                    Text(
                        text = "Preencha os campos corretamente.",
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(Modifier.height(20.dp))


                }

                !isValid ->{

                    Text(
                        text = "Email invalido.",
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(Modifier.height(20.dp))


                }

                resultadoRequest.isNotFound() -> {

                    Text(
                        text = "Email ou Senha incorreto",
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(Modifier.height(20.dp))

                }

                resultadoRequest.isFail() -> {

                    Text(
                        text = "Ocorreu um erro, Por favor tente mais tarde",
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(Modifier.height(20.dp))
                }

                resultadoRequest.isSucess() -> {

                    login()

                    CoroutineScope(Dispatchers.IO).launch {

                        viewmodel.clearResults()

                        viewmodel.emailChange("")
                        viewmodel.senhaChange("")
                    }

                }

            }


            StyledButton(
                onClick = {

                    isValid = "@" in email
                    isEmpty = email.isEmpty() || senha.isEmpty()

                    if (isValid && !isEmpty){
                        viewmodel.login()
                    }
                },
                text = {
                    if (isLoading){

                        CircularProgressIndicator(
                            color = MaterialTheme.colorScheme.background
                        )

                    } else {

                        Text(
                            text = "Entrar",
                            color = MaterialTheme.colorScheme.background
                        )
                    }
                },
                conteinerColor = MaterialTheme.colorScheme.primary
            )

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

            Spacer(Modifier.size(10.dp))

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

        }
    }
}