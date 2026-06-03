package mayckgomes.com.dateplan.presentation.settings.editName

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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.edit_name
import dateplan.composeapp.generated.resources.error_network_msg
import dateplan.composeapp.generated.resources.inputtext_new_name
import dateplan.composeapp.generated.resources.name_edited
import dateplan.composeapp.generated.resources.name_empty
import mayckgomes.com.dateplan.core.network.isOnline
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.presentation.components.icons.Icons
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledTextfield
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Preview
@Composable
fun EditNameScreen() {

    val viewmodel: EditNameViewmodel = koinViewModel()

    val name by viewmodel.name.collectAsStateWithLifecycle()
    val showOfflineErrorMessage by viewmodel.showOfflineErrorMessage.collectAsStateWithLifecycle()
    val showSucessMessage by viewmodel.showSucessMessage.collectAsStateWithLifecycle()
    val isLoading by viewmodel.isLoading.collectAsStateWithLifecycle()

    val network by viewmodel.network.collectAsStateWithLifecycle()

    var isNameEmpty by rememberSaveable { mutableStateOf(false) }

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
                    text = stringResource(Res.string.edit_name),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.size(25.dp))

                StyledTextfield(
                    value = name,
                    onValueChange = {

                        if (name.length < 50) {
                            viewmodel.changeName(it)
                        }

                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Person,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    },
                    label = stringResource(Res.string.inputtext_new_name),
                    isError = isNameEmpty,
                    errorText = stringResource(Res.string.name_empty)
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
                            text = stringResource(Res.string.name_edited),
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

                            isNameEmpty = name.trim().isEmpty()

                            if (!isNameEmpty) {

                                viewmodel.setNewName()

                            }

                        },
                        conteinerColor = MaterialTheme.colorScheme.primary
                    ) {

                        Text(
                            text = stringResource(Res.string.edit_name),
                            color = MaterialTheme.colorScheme.background
                        )

                    }
                }

            }

        }

    }

}