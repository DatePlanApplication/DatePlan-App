package mayckgomes.com.dateplan.presentation.register

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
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
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.checkbox_txt
import dateplan.composeapp.generated.resources.email
import dateplan.composeapp.generated.resources.email_conflited
import dateplan.composeapp.generated.resources.email_empty
import dateplan.composeapp.generated.resources.email_valid
import dateplan.composeapp.generated.resources.error_msg
import dateplan.composeapp.generated.resources.inputtext_email
import dateplan.composeapp.generated.resources.inputtext_name
import dateplan.composeapp.generated.resources.inputtext_password
import dateplan.composeapp.generated.resources.name
import dateplan.composeapp.generated.resources.name_empty
import dateplan.composeapp.generated.resources.password
import dateplan.composeapp.generated.resources.password_empty
import dateplan.composeapp.generated.resources.password_number
import dateplan.composeapp.generated.resources.password_size
import dateplan.composeapp.generated.resources.password_symbol
import dateplan.composeapp.generated.resources.password_uppercase
import dateplan.composeapp.generated.resources.privacy_policy_txt1
import dateplan.composeapp.generated.resources.privacy_policy_txt2
import dateplan.composeapp.generated.resources.register_title
import dateplan.composeapp.generated.resources.signup
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.core.utils.OpenUrl
import mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterResults
import mayckgomes.com.dateplan.presentation.components.LogoImage
import mayckgomes.com.dateplan.presentation.components.icons.Icons
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledTextfield
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

/*
*   Essa tela é organizada em layers
*/


@Composable
fun RegisterScreen(
    voltar: () -> Unit,
    menu: () -> Unit
) {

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

    val registerState by viewmodel.registerState.collectAsStateWithLifecycle()


    AppTheme {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(40.dp)
                .systemBarsPadding()
        ) {

            //layer da logo
            Box(
                modifier = Modifier.fillMaxSize()
            ) {
                LogoImage(modifier = Modifier.align(Alignment.TopCenter))
            }

            // layer do botão de voltar
            Box(
                modifier = Modifier
                    .fillMaxSize()
            ) {

                IconButton(onClick = {
                    voltar()
                }) {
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
                    .imePadding()

            ) {

                Spacer(Modifier.size(40.dp))

                Text(
                    text = stringResource(Res.string.register_title),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.height(67.dp))

                Text(
                    text = stringResource(Res.string.name),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.align(Alignment.Start),
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.height(15.dp))

                StyledTextfield(
                    value = nome,
                    onValueChange = {

                        if (nome.length < 50) {
                            viewmodel.nomeChange(it)
                        }

                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Person,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    },
                    label = stringResource(Res.string.inputtext_name),
                    isError = isNameEmpty,
                    errorText = stringResource(Res.string.name_empty)
                )

                Spacer(Modifier.height(20.dp))

                Text(
                    text = stringResource(Res.string.email),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.align(Alignment.Start),
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.height(15.dp))

                StyledTextfield(
                    value = email,
                    onValueChange = {

                        if (email.length < 50) {
                            viewmodel.emailChange(it)
                        }

                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Email,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    },
                    label = stringResource(Res.string.inputtext_email),
                    isError = isEmailEmpty || isEmailInvalid || isEmailConflited,
                    errorText = when {

                        isEmailEmpty -> stringResource(Res.string.email_empty)
                        isEmailInvalid -> stringResource(Res.string.email_valid)
                        isEmailConflited -> stringResource(Res.string.email_conflited)

                        else -> ""

                    }
                )

                Spacer(Modifier.height(20.dp))

                Text(
                    text = stringResource(Res.string.password),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.align(Alignment.Start),
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.height(15.dp))

                StyledTextfield(
                    value = senha,
                    onValueChange = { viewmodel.senhaChange(it) },
                    label = stringResource(Res.string.inputtext_password),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Password,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    },
                    trailingIcon = {

                        IconButton(onClick = {
                            viewmodel.showChange()
                        }) {

                            Icon(
                                imageVector = Icons.Eye,
                                contentDescription = "visibilidade"
                            )

                        }

                    },
                    isError = isPasswordEmpty || isPasswordInvalidSize || isPasswordInvalidUppercase || isPasswordInvalidNumber || isPasswordInvalidSymbol,
                    errorText = when {

                        isPasswordEmpty -> stringResource(Res.string.password_empty)
                        isPasswordInvalidSize -> stringResource(Res.string.password_size)
                        isPasswordInvalidUppercase -> stringResource(Res.string.password_uppercase)
                        isPasswordInvalidNumber -> stringResource(Res.string.password_number)
                        isPasswordInvalidSymbol -> stringResource(Res.string.password_symbol)

                        else -> ""

                    },
                    visualTransformation = if (!show) {
                        PasswordVisualTransformation('•')
                    } else {
                        VisualTransformation.None
                    }
                )


                Spacer(Modifier.height(10.dp))

                when (registerState) {

                    null -> {}

                    is RegisterResults.Sucess -> {

                        menu()

                        CoroutineScope(Dispatchers.IO).launch {

                            viewmodel.nomeChange("")
                            viewmodel.emailChange("")
                            viewmodel.senhaChange("")
                            viewmodel.setacceptPP()

                        }

                    }


                    is RegisterResults.Conflit -> {

                        isEmailConflited = true

                    }

                    else -> {

                        Text(
                            text = stringResource(Res.string.error_msg),
                            color = MaterialTheme.colorScheme.primary,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Spacer(Modifier.height(10.dp))

                    }
                }

                Spacer(Modifier.height(15.dp))

                Text(
                    text = buildAnnotatedString {
                        withStyle(style = SpanStyle(color = MaterialTheme.colorScheme.onBackground)) {
                            append(stringResource(Res.string.privacy_policy_txt1))
                        }
                        withStyle(style = SpanStyle(color = MaterialTheme.colorScheme.primary)) {
                            append(stringResource(Res.string.privacy_policy_txt2))
                        }
                        withStyle(style = SpanStyle(color = MaterialTheme.colorScheme.onBackground)) {
                            append(".")
                        }
                    },
                    modifier = Modifier.clickable {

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
                        text = stringResource(Res.string.checkbox_txt),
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

                        isEmailInvalid =
                            !Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}\$").matches(
                                email
                            )
                        isEmailEmpty = email.isEmpty()

                        isPasswordEmpty = senha.trim().isEmpty()
                        isPasswordInvalidSize = senha.length < 8
                        isPasswordInvalidUppercase = !senha.trim().any { it.isUpperCase() }
                        isPasswordInvalidNumber = !senha.trim().any { it.isDigit() }
                        isPasswordInvalidSymbol = !senha.trim().any { !it.isLetterOrDigit() }

                        if (
                            !isNameEmpty &&
                            !isEmailEmpty &&
                            !isEmailInvalid &&
                            !isPasswordEmpty &&
                            !isPasswordInvalidSize &&
                            !isPasswordInvalidUppercase &&
                            !isPasswordInvalidNumber &&
                            !isPasswordInvalidSymbol
                        ) {

                            viewmodel.register()
                        }
                    }
                ) {

                    if (isLoading) {

                        CircularProgressIndicator(color = MaterialTheme.colorScheme.background)

                    } else {

                        Text(
                            text = stringResource(Res.string.signup),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.background
                        )

                    }

                }

                if (showPP) {

                    viewmodel.setShowPP(false)

                    OpenUrl("https://dateplanapp.netlify.app/policy-privacy")

                }

            }
        }
    }
}