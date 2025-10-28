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
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources._1_hour_before
import dateplan.composeapp.generated.resources._2_hour_before
import dateplan.composeapp.generated.resources._30_minutes_before
import dateplan.composeapp.generated.resources.inputtext_name
import dateplan.composeapp.generated.resources.inputtext_password
import dateplan.composeapp.generated.resources.name
import dateplan.composeapp.generated.resources.password
import dateplan.composeapp.generated.resources.password_empty
import dateplan.composeapp.generated.resources.password_number
import dateplan.composeapp.generated.resources.password_size
import dateplan.composeapp.generated.resources.password_symbol
import dateplan.composeapp.generated.resources.password_uppercase
import dateplan.composeapp.generated.resources.profile
import dateplan.composeapp.generated.resources.save
import dateplan.composeapp.generated.resources.settings
import dateplan.composeapp.generated.resources.show_notifications
import dateplan.composeapp.generated.resources.show_notifications_text
import mayckgomes.com.dateplan.components.LogoImage
import mayckgomes.com.dateplan.components.icons.Icons
import mayckgomes.com.dateplan.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.components.styledComponents.StyledTextfield
import mayckgomes.com.dateplan.theme.theme.AppTheme
import mayckgomes.com.dateplan.utils.GetVersion
import org.jetbrains.compose.resources.stringResource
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
    val timeNotificationOptions = listOf(stringResource(Res.string._2_hour_before),stringResource(Res.string._1_hour_before),stringResource(Res.string._30_minutes_before))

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
                    text = stringResource(Res.string.settings),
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
                        text = stringResource(Res.string.profile),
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
                            text = stringResource(Res.string.name),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )

                        Spacer(Modifier.size(10.dp))

                        StyledTextfield(
                            value = name,
                            onValueChange = {viewmodel.updateName(it)},
                            label = stringResource(Res.string.inputtext_name)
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
                                text = stringResource(Res.string.save),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.background
                            )

                        }

                        Spacer(Modifier.size(20.dp))

                        Text(
                            text = stringResource(Res.string.password),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )

                        Spacer(Modifier.size(10.dp))

                        StyledTextfield(
                            value = password,
                            onValueChange = {viewmodel.updatePassword(it)},
                            label = stringResource(Res.string.inputtext_password),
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

                                isPasswordEmpty -> stringResource(Res.string.password_empty)
                                isPasswordInvalidSize -> stringResource(Res.string.password_size)
                                isPasswordInvalidUppercase -> stringResource(Res.string.password_uppercase)
                                isPasswordInvalidNumber -> stringResource(Res.string.password_number)
                                isPasswordInvalidSymbol -> stringResource(Res.string.password_symbol)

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
                                text = stringResource(Res.string.save),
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
                        text = stringResource(Res.string.show_notifications_text),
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
                            text = stringResource(Res.string.show_notifications),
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