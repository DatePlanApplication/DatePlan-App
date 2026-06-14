package mayckgomes.com.dateplan.presentation.screens.main.profile.settings.changePassword

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.change_password
import dateplan.composeapp.generated.resources.error_network_msg
import dateplan.composeapp.generated.resources.inputtext_new_password
import dateplan.composeapp.generated.resources.password_changed
import dateplan.composeapp.generated.resources.password_empty
import dateplan.composeapp.generated.resources.password_number
import dateplan.composeapp.generated.resources.password_size
import dateplan.composeapp.generated.resources.password_symbol
import dateplan.composeapp.generated.resources.password_uppercase
import mayckgomes.com.dateplan.core.network.isOnline
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.presentation.components.icons.Icons
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledTextfield
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ChangePasswordScreen(
    logout: () -> Unit
) {

    val viewmodel: ChangePasswordViewmodel = koinViewModel()

    val password by viewmodel.password.collectAsStateWithLifecycle()
    val showPassword by viewmodel.showPassword.collectAsStateWithLifecycle()
    val showOfflineErrorMessage by viewmodel.showOfflineErrorMessage.collectAsStateWithLifecycle()
    val showSucessMessage by viewmodel.showSucessMessage.collectAsStateWithLifecycle()
    val isLoading by viewmodel.isLoading.collectAsStateWithLifecycle()

    val network by viewmodel.network.collectAsStateWithLifecycle()

    var isPasswordInvalidSize by remember { mutableStateOf(false) }
    var isPasswordInvalidUppercase by remember { mutableStateOf(false) }
    var isPasswordInvalidNumber by remember { mutableStateOf(false) }
    var isPasswordInvalidSymbol by remember { mutableStateOf(false) }
    var isPasswordEmpty by remember { mutableStateOf(false) }

    AppTheme {

        if (isLoading) {

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxWidth()
            ) {

                CircularProgressIndicator()

            }

        } else {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(horizontal = 24.dp)
            ) {

                Text(
                    text = stringResource(Res.string.change_password),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.size(25.dp))

                StyledTextfield(
                    value = password,
                    onValueChange = { viewmodel.changePassword(it) },
                    label = stringResource(Res.string.inputtext_new_password),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Password,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    },
                    trailingIcon = {

                        IconButton(onClick = {
                            viewmodel.setShowPassword(!showPassword)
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
                    visualTransformation = if (!showPassword) {
                        PasswordVisualTransformation('•')
                    } else {
                        VisualTransformation.None
                    }
                )

                when {

                    showOfflineErrorMessage -> {

                        Spacer(Modifier.size(12.dp))

                        Text(
                            text = stringResource(Res.string.error_network_msg),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )

                    }

                    showSucessMessage -> {

                        Spacer(Modifier.size(12.dp))

                        Text(
                            text = stringResource(Res.string.password_changed),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )

                    }

                }

                Spacer(Modifier.size(12.dp))

                AnimatedVisibility(network.isOnline()){

                    StyledButton(
                        onClick = {

                            isPasswordEmpty = password.trim().isEmpty()
                            isPasswordInvalidSize = password.length < 8
                            isPasswordInvalidUppercase = !password.trim().any { it.isUpperCase() }
                            isPasswordInvalidNumber = !password.trim().any { it.isDigit() }
                            isPasswordInvalidSymbol = !password.trim().any { !it.isLetterOrDigit() }

                            if (
                                !isPasswordEmpty &&
                                !isPasswordInvalidSize &&
                                !isPasswordInvalidUppercase &&
                                !isPasswordInvalidNumber &&
                                !isPasswordInvalidSymbol
                            ) {

                                viewmodel.setNewPassword(
                                    onSucess = logout
                                )

                            }

                        },
                        conteinerColor = MaterialTheme.colorScheme.primary
                    ) {

                        Text(
                            text = stringResource(Res.string.change_password),
                            color = MaterialTheme.colorScheme.background
                        )

                    }
                }

            }

        }

    }

}