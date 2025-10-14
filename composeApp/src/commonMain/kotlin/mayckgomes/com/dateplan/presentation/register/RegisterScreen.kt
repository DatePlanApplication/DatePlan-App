package mayckgomes.com.dateplan.presentation.register

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.components.LogoImage
import mayckgomes.com.dateplan.components.icons.Icons
import mayckgomes.com.dateplan.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.components.styledComponents.StyledTextfield
import mayckgomes.com.dateplan.domain.models.register.isConflited
import mayckgomes.com.dateplan.domain.models.register.isFail
import mayckgomes.com.dateplan.domain.models.register.isSucess
import mayckgomes.com.dateplan.theme.theme.AppTheme
import mayckgomes.com.dateplan.utils.OpenUrl
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

/*
*   Essa tela é organizada em layers
*/


@Preview
@Composable
fun RegisterScreen(
    voltar: () -> Unit,
    menu: () -> Unit
){

    val viewmodel: RegisterViewmodel = koinViewModel()

    val nome by viewmodel.nome.collectAsStateWithLifecycle()
    val email by viewmodel.email.collectAsStateWithLifecycle()
    val senha by viewmodel.senha.collectAsStateWithLifecycle()

    val show by viewmodel.show.collectAsStateWithLifecycle()
    val isLoading by viewmodel.isLoading.collectAsStateWithLifecycle()
    val showPP by viewmodel.showPP.collectAsStateWithLifecycle()
    val acceptPP by viewmodel.acceptPP.collectAsStateWithLifecycle()

    // neste caso usasse remember pois, se usado o stateFlow, haverá problemas de sincronização
    var isNameEmpty by remember { mutableStateOf(false) }

    var isEmailConflited by remember { mutableStateOf(false) }
    var isEmailInvalid by remember { mutableStateOf(false) }
    var isEmailEmpty by remember { mutableStateOf(false) }

    var isPasswordInvalidSize by remember { mutableStateOf(false) }
    var isPasswordInvalidUppercase by remember { mutableStateOf(false) }
    var isPasswordInvalidNumber by remember { mutableStateOf(false) }
    var isPasswordInvalidSymbol by remember { mutableStateOf(false) }
    var isPasswordEmpty by remember { mutableStateOf(false) }

    val resultadoRequest by viewmodel.resultadoRequest.collectAsStateWithLifecycle()


    AppTheme {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(40.dp)
                .systemBarsPadding()
        ){

            //layer da logo
            Box(
                modifier = Modifier.fillMaxSize()
            ){
                LogoImage(modifier = Modifier.align(Alignment.TopCenter))
            }

            // layer do botão de voltar
            Box(
                modifier = Modifier
                    .fillMaxSize()
            ){

                IconButton(onClick = {
                    voltar()
                }){
                    Icon(
                        imageVector = Icons.BackArrow,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            // layer dos campos e botão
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
                    text = "Nome",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.align(Alignment.Start),
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.height(15.dp))

                StyledTextfield(
                    value = nome,
                    onValueChange = {

                        if (nome.length < 50){
                            viewmodel.nomeChange(it)
                        }

                    },
                    label = "Digite seu nome...",
                    isError = isNameEmpty,
                    errorText = "Precisa colocar um nome"
                )

                Spacer(Modifier.height(20.dp))

                Text(
                    text = "Email",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.align(Alignment.Start),
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.height(15.dp))

                StyledTextfield(
                    value = email,
                    onValueChange = {

                        if (email.length < 50){
                            viewmodel.emailChange(it)
                        }

                    },
                    label = "Digite seu email...",
                    isError = isEmailEmpty || isEmailInvalid || isEmailConflited,
                    errorText = when{

                        isEmailEmpty -> "Digite um email."
                        isEmailInvalid -> "Digite um email valido."
                        isEmailConflited -> "Já Existe uma conta com esse email!"

                        else -> ""

                    }
                )

                Spacer(Modifier.height(20.dp))

                Text(
                    text = "Senha",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.align(Alignment.Start),
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.height(15.dp))

                StyledTextfield(
                    value = senha,
                    onValueChange = { viewmodel.senhaChange(it) },
                    label = "Digite sua senha...",
                    trailingIcon = {

                        IconButton(onClick = {
                            viewmodel.showChange()
                        }){

                            Icon(
                                imageVector = Icons.Eye,
                                contentDescription = "visibilidade"
                            )

                        }

                    },
                    isError = isPasswordEmpty || isPasswordInvalidSize || isPasswordInvalidUppercase || isPasswordInvalidNumber || isPasswordInvalidSymbol,
                    errorText = when{

                        isPasswordEmpty -> "Digite uma senha"
                        isPasswordInvalidSize -> "A senha deve ter 8 digitos"
                        isPasswordInvalidUppercase -> "A senha deve ter uma letra maiuscula"
                        isPasswordInvalidNumber -> "A senha deve ter um digito"
                        isPasswordInvalidSymbol -> "A senha deve ter um caractere especial"

                        else -> ""

                    },
                    visualTransformation = if (!show) {
                        PasswordVisualTransformation('•')
                    } else {
                        VisualTransformation.None
                    }
                )


                Spacer(Modifier.height(10.dp))

                when{

                    resultadoRequest.isFail() -> {

                        Text(
                            text = "Ocorreu um erro, Porfavor tente mais tarde",
                            color = MaterialTheme.colorScheme.primary,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Spacer(Modifier.height(10.dp))

                    }

                    resultadoRequest.isConflited() -> {

                        isEmailConflited = true

                    }

                    resultadoRequest.isSucess() -> {

                        menu()

                        CoroutineScope(Dispatchers.IO).launch {

                            viewmodel.clearResults()
                            viewmodel.nomeChange("")
                            viewmodel.emailChange("")
                            viewmodel.senhaChange("")
                            viewmodel.setacceptPP()

                        }

                    }

                }

                Spacer(Modifier.height(15.dp))

                Text(
                    text = buildAnnotatedString {
                        withStyle(style = SpanStyle(color = MaterialTheme.colorScheme.onBackground)) {
                            append("Para continuar se cadastrando no aplicativo, é necessário ler e concordar com nossa ")
                        }
                        withStyle(style = SpanStyle(color = MaterialTheme.colorScheme.primary)) {
                            append("Política de Privacidade.")
                        }
                    },
                    modifier = Modifier.clickable{

                        viewmodel.setShowPP(true)

                    },
                    style = MaterialTheme.typography.bodySmall
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = acceptPP,
                        onCheckedChange = {
                            viewmodel.setacceptPP()
                        },
                        colors = CheckboxDefaults.colors(
                            checkedColor = MaterialTheme.colorScheme.primary,
                            checkmarkColor = MaterialTheme.colorScheme.background
                        ),
                        modifier = Modifier.clip(RoundedCornerShape(0.25f))
                    )

                    Text(
                        text = "Li e Aceito.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                Spacer(Modifier.height(15.dp))

                StyledButton(
                    enable = acceptPP,
                    conteinerColor = MaterialTheme.colorScheme.primary,
                    onClick = {

                        isNameEmpty = nome.trim().isEmpty()

                        isEmailInvalid = "@" !in email
                        isEmailEmpty =  email.isEmpty()

                        isPasswordEmpty = senha.trim().isEmpty()
                        isPasswordInvalidSize = senha.length < 8
                        isPasswordInvalidUppercase = !senha.trim().any { it.isUpperCase() }
                        isPasswordInvalidNumber = !senha.trim().any { it.isDigit() }
                        isPasswordInvalidSymbol = !senha.trim().any { !it.isLetterOrDigit() }

                        if (!isNameEmpty && !isEmailEmpty && !isEmailInvalid && !isPasswordEmpty && !isPasswordInvalidSize && !isPasswordInvalidUppercase && !isPasswordInvalidNumber && !isPasswordInvalidSymbol){
                            viewmodel.register()
                        }
                    }
                ) {

                    if (isLoading){

                        CircularProgressIndicator(color = MaterialTheme.colorScheme.background)

                    } else {

                        Text(
                            text = "Cadastrar",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.background
                        )

                    }

                }

                if (showPP){

                    viewmodel.setShowPP(false)

                    OpenUrl("https://mayckgomes.github.io/Politica-de-privacidade-DatePlan/Política%20de%20Privacidade%20–%20DatePlan.pdf")

                }

            }
        }
    }
}