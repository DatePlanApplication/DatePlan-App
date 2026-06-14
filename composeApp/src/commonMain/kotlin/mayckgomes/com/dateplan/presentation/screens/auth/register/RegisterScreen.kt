package mayckgomes.com.dateplan.presentation.screens.auth.register

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.withLink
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
import dateplan.composeapp.generated.resources.terms_of_use
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.core.utils.Redirect
import mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterResults
import mayckgomes.com.dateplan.presentation.components.LogoImage
import mayckgomes.com.dateplan.presentation.components.icons.Icons
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledTextfield
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    back: () -> Unit,
    menu: () -> Unit
) {

    val viewmodel: RegisterViewmodel = koinViewModel()

    val name by viewmodel.name.collectAsStateWithLifecycle()
    val email by viewmodel.email.collectAsStateWithLifecycle()
    val password by viewmodel.password.collectAsStateWithLifecycle()

    val show by viewmodel.show.collectAsStateWithLifecycle()
    val isLoading by viewmodel.isLoading.collectAsStateWithLifecycle()
    val showPolicyPrivacy by viewmodel.showPolicyPrivacy.collectAsStateWithLifecycle()
    val showTermsOfUse by viewmodel.showTermsOFUse.collectAsStateWithLifecycle()
    val acceptContracts by viewmodel.acceptContracts.collectAsStateWithLifecycle()

    val scope = rememberCoroutineScope()

    val nameFocusRequester = remember { FocusRequester() }
    val nameBringIntoViewRequester = remember { BringIntoViewRequester() }

    val emailFocusRequester = remember { FocusRequester() }
    val emailBringIntoViewRequester = remember { BringIntoViewRequester() }

    val passwordFocusRequester = remember { FocusRequester() }
    val passwordBringIntoViewRequester = remember { BringIntoViewRequester() }

    val focusManager = LocalFocusManager.current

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
    val verticalState = rememberScrollState()

    AppTheme {

        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(top = 40.dp, start = 40.dp, end = 40.dp)
                .systemBarsPadding(),
            topBar = {

                CenterAlignedTopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
                    title = { LogoImage()},
                    navigationIcon = {

                        IconButton(
                            onClick = {
                                back()
                            }
                        ) {
                            Icon(
                                imageVector = Icons.BackArrow,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onBackground
                            )
                        }
                    }
                )

            }

        ) { paddingValues ->

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(verticalState)
                    .padding(paddingValues)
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
                    modifier = Modifier
                        .focusRequester(nameFocusRequester)
                        .bringIntoViewRequester(nameBringIntoViewRequester)
                        .onFocusChanged { focusState ->

                            if (focusState.isFocused) {

                                scope.launch {

                                    delay(50)

                                    nameBringIntoViewRequester.bringIntoView()

                                }

                            }

                        },
                    value = name,
                    onValueChange = {

                        if (name.length < 50) {
                            viewmodel.nameChange(it)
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
                    errorText = stringResource(Res.string.name_empty),
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Next
                    ),
                    keyboardActions = KeyboardActions(
                        onNext = {
                            emailFocusRequester.requestFocus()
                        }
                    )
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

                    },
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Next
                    ),
                    keyboardActions = KeyboardActions(
                        onNext = {
                            passwordFocusRequester.requestFocus()
                        }
                    )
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


                Spacer(Modifier.height(10.dp))

                when (registerState) {

                    null -> {}

                    is RegisterResults.Sucess -> {

                        menu()

                        CoroutineScope(Dispatchers.IO).launch {

                            viewmodel.nameChange("")
                            viewmodel.emailChange("")
                            viewmodel.passwordChange("")
                            viewmodel.setacceptContracts()

                        }

                    }


                    is RegisterResults.Conflit -> {

                        isEmailConflited = true

                    }

                    is RegisterResults.Error -> {}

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

                        append(stringResource(Res.string.privacy_policy_txt1))

                        withLink(
                            LinkAnnotation.Clickable(
                                tag = "privacy_policy",
                                linkInteractionListener = {
                                    viewmodel.setShowPolicyPrivacy(true)
                                }
                            )
                        ) {
                            withStyle(
                                SpanStyle(color = MaterialTheme.colorScheme.primary)
                            ) {
                                append(stringResource(Res.string.privacy_policy_txt2))
                            }
                        }

                        append(", ")

                        withLink(
                            LinkAnnotation.Clickable(
                                tag = "terms_of_use",
                                linkInteractionListener = {
                                    viewmodel.setShowTermsOFUse(true)
                                }
                            )
                        ) {
                            withStyle(
                                SpanStyle(color = MaterialTheme.colorScheme.primary)
                            ) {
                                append(stringResource(Res.string.terms_of_use))
                            }
                        }

                        append(".")
                    },
                    style = MaterialTheme.typography.bodySmall
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = acceptContracts,
                        onCheckedChange = {
                            viewmodel.setacceptContracts()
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
                    enable = acceptContracts,
                    conteinerColor = MaterialTheme.colorScheme.primary,
                    onClick = {

                        isNameEmpty = name.trim().isEmpty()

                        isEmailInvalid =
                            !Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}\$").matches(
                                email
                            )
                        isEmailEmpty = email.isEmpty()

                        isPasswordEmpty = password.trim().isEmpty()
                        isPasswordInvalidSize = password.length < 8
                        isPasswordInvalidUppercase = !password.trim().any { it.isUpperCase() }
                        isPasswordInvalidNumber = !password.trim().any { it.isDigit() }
                        isPasswordInvalidSymbol = !password.trim().any { !it.isLetterOrDigit() }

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

                if (showPolicyPrivacy) {

                    viewmodel.setShowPolicyPrivacy(false)

                    Redirect.PolicyPrivacy()

                }

                if (showTermsOfUse) {

                    viewmodel.setShowTermsOFUse(false)

                    Redirect.TermsOfUse()

                }

            }
        }

    }
}

@Composable
fun RegisterPreview(){
    RegisterScreen(
        back = {},
        menu = {}
    )
}