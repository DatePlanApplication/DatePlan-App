package mayckgomes.com.dateplan.presentation.screens.auth.login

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
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.continue_with
import dateplan.composeapp.generated.resources.divider_text
import dateplan.composeapp.generated.resources.email
import dateplan.composeapp.generated.resources.email_empty
import dateplan.composeapp.generated.resources.email_or_password_incorrect
import dateplan.composeapp.generated.resources.error_msg
import dateplan.composeapp.generated.resources.google_conflict
import dateplan.composeapp.generated.resources.inputtext_email
import dateplan.composeapp.generated.resources.inputtext_password
import dateplan.composeapp.generated.resources.login
import dateplan.composeapp.generated.resources.login_msg
import dateplan.composeapp.generated.resources.login_title
import dateplan.composeapp.generated.resources.password
import dateplan.composeapp.generated.resources.password_empty
import dateplan.composeapp.generated.resources.register_title
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults
import mayckgomes.com.dateplan.presentation.components.LogoImage
import mayckgomes.com.dateplan.presentation.components.dialog.simpleDialog.SimpleDialog
import mayckgomes.com.dateplan.presentation.components.icons.Icons
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledOutlinedButton
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledTextfield
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun LoginScreen(
    register: () -> Unit,
    main: () -> Unit
) {

    val viewmodel: LoginViewmodel = koinViewModel()

    val scope = rememberCoroutineScope()

    val focusManager = LocalFocusManager.current

    val email by viewmodel.email.collectAsStateWithLifecycle()
    val emailFocusRequester = remember { FocusRequester() }
    val emailBringIntoViewRequester = remember { BringIntoViewRequester() }

    val password by viewmodel.password.collectAsStateWithLifecycle()
    val passwordFocusRequester = remember { FocusRequester() }
    val passwordBringIntoViewRequester = remember { BringIntoViewRequester() }

    val isLoading by viewmodel.isLoading.collectAsStateWithLifecycle()
    val isLoadingGoogle by viewmodel.isLoadingGoogle.collectAsStateWithLifecycle()
    val showConflictEmail by viewmodel.showConflictEmail.collectAsStateWithLifecycle()
    val loginState by viewmodel.loginState.collectAsStateWithLifecycle()

    //neste caso usa-se remember pois, se usado o stateFlow, haverá problemas de sincronização
    var isEmailEmpty by remember { mutableStateOf(false) }
    var isPasswordEmpty by remember { mutableStateOf(false) }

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
                text = stringResource(Res.string.login_title),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(Modifier.height(67.dp))

            Text(
                text = stringResource(Res.string.email),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.align(Alignment.Start),
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(Modifier.height(15.dp))

            StyledTextfield(
                modifier = Modifier
                    .focusRequester(emailFocusRequester)
                    .bringIntoViewRequester(emailBringIntoViewRequester)
                    .onFocusChanged { focusState ->

                        if (focusState.isFocused) {

                            scope.launch {

                                delay(50)
                                emailBringIntoViewRequester.bringIntoView()

                            }

                        }

                    },
                value = email,
                onValueChange = { viewmodel.emailChange(it) },
                label = stringResource(Res.string.inputtext_email),
                isError = isEmailEmpty,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Email,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                errorText = if (isEmailEmpty) stringResource(Res.string.email_empty) else "",
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions(
                    onNext = {passwordFocusRequester.requestFocus()}
                )
            )

            Spacer(Modifier.height(30.dp))

            Text(
                text = stringResource(Res.string.password),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.align(Alignment.Start),
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(Modifier.height(15.dp))

            StyledTextfield(
                modifier = Modifier
                    .focusRequester(passwordFocusRequester)
                    .bringIntoViewRequester(passwordBringIntoViewRequester)
                    .onFocusChanged { focusState ->

                        if (focusState.isFocused) {

                            scope.launch {

                                delay(50)

                                passwordBringIntoViewRequester.bringIntoView()

                            }

                        }

                    },
                value = password,
                onValueChange = { viewmodel.passwordChange(it) },
                label = stringResource(Res.string.inputtext_password),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Password,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                trailingIcon = {

                    IconButton(onClick = { viewmodel.showChange() }) {

                        Icon(
                            imageVector = Icons.Eye,
                            contentDescription = "visibilidade"
                        )

                    }

                },
                isError = isPasswordEmpty,
                errorText = if (isPasswordEmpty) stringResource(Res.string.password_empty) else "",
                visualTransformation = if (show) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation('•')
                },
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = {
                        focusManager.clearFocus()
                    }
                )
            )

            Spacer(Modifier.height(20.dp))

            when (loginState) {

                is LoginResults.Sucess -> {

                    main()

                    CoroutineScope(Dispatchers.IO).launch {
                        viewmodel.emailChange("")
                        viewmodel.passwordChange("")
                    }

                }

                is LoginResults.NotFound -> {

                    Text(
                        text = stringResource(Res.string.email_or_password_incorrect),
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(Modifier.height(20.dp))

                }

                is LoginResults.Offline -> {

                    Text(
                        text = stringResource(Res.string.error_msg),
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(Modifier.height(20.dp))
                }

                else -> {}


            }


            StyledButton(
                onClick = {

                    isEmailEmpty = email.trim().isEmpty()
                    isPasswordEmpty = password.trim().isEmpty()

                    if (!isEmailEmpty && !isPasswordEmpty) {
                        viewmodel.login()
                    }
                },
                text = {
                    if (isLoading) {

                        CircularProgressIndicator(
                            color = MaterialTheme.colorScheme.background
                        )

                    } else {

                        Text(
                            text = stringResource(Res.string.login),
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
            ) {

                HorizontalDivider(
                    modifier = Modifier.weight(0.4f),
                    thickness = 2.dp,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.width(10.dp))

                Text(
                    text = stringResource(Res.string.divider_text),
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

            StyledOutlinedButton(
                enable = !isLoadingGoogle,
                onClick = { viewmodel.googleGetCredentials( main ) },
                conteinerColor = MaterialTheme.colorScheme.background,
                borderColor = MaterialTheme.colorScheme.primary
            ){

                if (isLoadingGoogle){
                    CircularProgressIndicator()
                } else {
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ){
                        Text(
                            text = stringResource(Res.string.continue_with),
                            color = MaterialTheme.colorScheme.onBackground
                        )

                        Spacer(Modifier.size(10.dp))

                        Icon(
                            imageVector = Icons.Google,
                            tint = Color.Unspecified,
                            contentDescription = "google"
                        )
                    }
                }

            }

            Spacer(Modifier.size(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = stringResource(Res.string.login_msg),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = stringResource(Res.string.register_title),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.clickable {
                        register()
                    }
                )
            }

        }

        if (showConflictEmail){

            SimpleDialog(
                textMain = stringResource(Res.string.google_conflict),
                onConfirmRequest = { viewmodel.setshowConflictEmail(false) }
            )

        }

    }
}

@Composable
fun LoginPreview(){
    LoginScreen(
        register = { },
        main = { }
    )
}