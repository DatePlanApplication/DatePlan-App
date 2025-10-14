package mayckgomes.com.dateplan.presentation.config

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import mayckgomes.com.dateplan.components.LogoImage
import mayckgomes.com.dateplan.components.icons.Icons
import mayckgomes.com.dateplan.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.components.styledComponents.StyledTextfield
import mayckgomes.com.dateplan.theme.theme.AppTheme
import mayckgomes.com.dateplan.utils.GetVersion
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfigScreen(
    back: () -> Unit
) {

    val viewmodel: ConfigViewmodel = koinViewModel()

    val name by viewmodel.name.collectAsStateWithLifecycle()
    val password by viewmodel.password.collectAsStateWithLifecycle()
    val showPassword by viewmodel.showPassword.collectAsStateWithLifecycle()
    val showProfileConfig by viewmodel.showProfileConfig.collectAsStateWithLifecycle()
    val showNotificationConfig by viewmodel.showNotificationConfig.collectAsStateWithLifecycle()

    var isPasswordInvalidSize by remember { mutableStateOf(false) }
    var isPasswordInvalidUppercase by remember { mutableStateOf(false) }
    var isPasswordInvalidNumber by remember { mutableStateOf(false) }
    var isPasswordInvalidSymbol by remember { mutableStateOf(false) }
    var isPasswordEmpty by remember { mutableStateOf(false) }

    val timeNotificationOption by viewmodel.timeNotificationOption.collectAsStateWithLifecycle()
    val timeNotificationOptions = listOf("2h antes","1h antes", "30min antes")

    val buildVersion: GetVersion = koinInject()

    AppTheme {

        Scaffold(
            modifier = Modifier.fillMaxSize(),

            topBar = {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
                    title = {
                        LogoImage()
                    },
                    navigationIcon = {
                        IconButton(onClick = {
                            back()
                        }){
                            Icon(
                                imageVector = Icons.BackArrow,
                                contentDescription = "Back",
                                tint = MaterialTheme.colorScheme.onBackground
                            )
                        }
                    }
                )
            },

            bottomBar = {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .safeContentPadding()
                ){
                    Spacer(Modifier.size(30.dp))

                    Text(
                        text = buildVersion.getValue(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }

            }


        ) { paddingValues ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 24.dp)
                    .verticalScroll(rememberScrollState())
            ){

                Spacer(Modifier.size(40.dp))

                Text(
                    text = "Configurações",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.size(40.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable{

                            viewmodel.updateShowProfileConfig(!showProfileConfig)

                        }
                    ,
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Perfil",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )


                    Icon(
                        modifier = Modifier.rotate(if (showProfileConfig) 180f else 0f),
                        imageVector = Icons.DownArrow,
                        contentDescription = "edit profile options"
                    )

                }

                AnimatedVisibility(showProfileConfig){

                    Column {

                        Spacer(Modifier.size(20.dp))

                        Text(
                            text = "Nome",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )

                        Spacer(Modifier.size(10.dp))

                        StyledTextfield(
                            value = name,
                            onValueChange = {viewmodel.updateName(it)},
                            label = "Digite seu novo nome..."
                        )

                        Spacer(Modifier.size(15.dp))

                        StyledButton(
                            onClick = {
                                viewmodel.updateName()
                                back()
                            },
                            enable = name.trim() != "",
                            conteinerColor = MaterialTheme.colorScheme.primary
                        ){

                            Text(
                                text = "Salvar novo nome",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.background
                            )

                        }

                        Spacer(Modifier.size(20.dp))

                        Text(
                            text = "Senha",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )

                        Spacer(Modifier.size(10.dp))

                        StyledTextfield(
                            value = password,
                            onValueChange = {viewmodel.updatePassword(it)},
                            label = "Digite sua nova senha...",
                            trailingIcon = {

                                IconButton(
                                    onClick = {
                                        viewmodel.updateShowPassword(!showPassword)
                                    }
                                ) {

                                    Icon(
                                        imageVector = Icons.Eye,
                                        contentDescription = "See password"
                                    )
                                }
                            },
                            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation('•'),
                            isError = isPasswordEmpty || isPasswordInvalidSize || isPasswordInvalidUppercase || isPasswordInvalidNumber || isPasswordInvalidSymbol,
                            errorText = when{

                                isPasswordEmpty -> "Digite uma senha"
                                isPasswordInvalidSize -> "A senha deve ter 8 digitos"
                                isPasswordInvalidUppercase -> "A senha deve ter uma letra maiuscula"
                                isPasswordInvalidNumber -> "A senha deve ter um digito"
                                isPasswordInvalidSymbol -> "A senha deve ter um caractere especial"

                                else -> ""

                            },
                        )

                        Spacer(Modifier.size(15.dp))

                        StyledButton(
                            onClick = {

                                isPasswordEmpty = password.trim().isEmpty()
                                isPasswordInvalidSize = password.length < 8
                                isPasswordInvalidUppercase = !password.trim().any { it.isUpperCase() }
                                isPasswordInvalidNumber = !password.trim().any { it.isDigit() }
                                isPasswordInvalidSymbol = !password.trim().any { !it.isLetterOrDigit() }

                                if (!isPasswordEmpty && !isPasswordInvalidSize && !isPasswordInvalidUppercase && !isPasswordInvalidNumber && !isPasswordInvalidSymbol) {

                                    viewmodel.updatePassword()
                                    back()

                                }
                            },
                            enable = password.trim() != "",
                            conteinerColor = MaterialTheme.colorScheme.primary
                        ){

                            Text(
                                text = "Salvar nova senha",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.background
                            )

                        }

                    }

                }

                Spacer(Modifier.size(30.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable{

                            viewmodel.updateShowNotificationConfig(!showNotificationConfig)

                        }
                    ,
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Notificações",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )


                    Icon(
                        modifier = Modifier.rotate(if (showNotificationConfig) 180f else 0f),
                        imageVector = Icons.DownArrow,
                        contentDescription = "edit notification options"
                    )

                }

                AnimatedVisibility(showNotificationConfig){

                    Column {

                        Spacer(Modifier.size(20.dp))

                        Text(
                            text = "Mostrar notificação",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )

                        Spacer(Modifier.size(10.dp))

                        SingleChoiceSegmentedButtonRow(
                            modifier = Modifier.fillMaxWidth()
                        ) {

                            timeNotificationOptions.forEachIndexed { index, text ->

                                SegmentedButton(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = SegmentedButtonDefaults.colors(
                                        activeContainerColor = MaterialTheme.colorScheme.primary,
                                        activeContentColor = MaterialTheme.colorScheme.background,
                                        activeBorderColor = MaterialTheme.colorScheme.primary,
                                        inactiveContainerColor = MaterialTheme.colorScheme.background,
                                        inactiveContentColor = MaterialTheme.colorScheme.primary,
                                        inactiveBorderColor = MaterialTheme.colorScheme.primary
                                    ),
                                    shape = SegmentedButtonDefaults.itemShape(
                                        index = index,
                                        count = timeNotificationOptions.size
                                    ),
                                    onClick = {
                                        viewmodel.changeTimeNotification(index)
                                    },
                                    selected = index == timeNotificationOption,
                                    label = {Text(text)}
                                )

                            }

                        }



                    }

                }

            }
        }
    }
}