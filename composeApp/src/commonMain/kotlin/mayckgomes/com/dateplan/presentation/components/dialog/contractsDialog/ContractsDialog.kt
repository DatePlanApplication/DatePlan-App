package mayckgomes.com.dateplan.presentation.components.dialog.contractsDialog

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.all_contract
import dateplan.composeapp.generated.resources.`continue`
import dateplan.composeapp.generated.resources.logout
import dateplan.composeapp.generated.resources.policy_privacy
import dateplan.composeapp.generated.resources.policy_privacy_contract
import dateplan.composeapp.generated.resources.terms_of_use
import dateplan.composeapp.generated.resources.terms_of_use_contract
import dateplan.composeapp.generated.resources.warning
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.core.utils.Redirect
import mayckgomes.com.dateplan.presentation.components.icons.Icons
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledOutlinedButton
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContractsDialog(
    type: ContractsDialogType,
    onDimissRequest: () -> Unit,
    onConfirmRequest: () -> Unit,
) {

    var redirectPolicyPrivacy by rememberSaveable{ mutableStateOf(false) }
    var redirectTermsOfUse by rememberSaveable{ mutableStateOf(false) }

    AppTheme {
        BasicAlertDialog(onDismissRequest = {}) {

            Surface(
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.padding(20.dp)
            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Spacer(Modifier.size(20.dp))

                    Icon(
                        imageVector = Icons.Warning,
                        contentDescription = "Warning",
                        tint = MaterialTheme.colorScheme.primary

                    )

                    Spacer(Modifier.size(20.dp))

                    Text(
                        text = stringResource(Res.string.warning),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(Modifier.size(20.dp))

                    when(type){

                        ContractsDialogType.All -> {

                            Text(
                                text = stringResource(Res.string.all_contract),
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onBackground,
                                style = MaterialTheme.typography.bodyMedium
                            )

                        }

                        ContractsDialogType.PolicyPrivacy -> {

                            Text(
                                text = stringResource(Res.string.policy_privacy_contract),
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onBackground,
                                style = MaterialTheme.typography.bodyMedium
                            )

                        }

                        ContractsDialogType.TermsOfUse -> {

                            Text(
                                text = stringResource(Res.string.terms_of_use_contract),
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onBackground,
                                style = MaterialTheme.typography.bodyMedium
                            )

                        }

                    }

                    Spacer(Modifier.size(20.dp))

                    if(type == ContractsDialogType.All || type == ContractsDialogType.TermsOfUse) {

                        StyledOutlinedButton(
                            onClick = { redirectTermsOfUse = true },
                            conteinerColor = MaterialTheme.colorScheme.surface,
                            borderColor = MaterialTheme.colorScheme.surface
                        ) {

                            Text(
                                text = stringResource(Res.string.terms_of_use),
                                color = MaterialTheme.colorScheme.primary
                            )

                        }

                    }

                    if (type == ContractsDialogType.All || type == ContractsDialogType.PolicyPrivacy) {

                        StyledOutlinedButton(
                            onClick = { redirectPolicyPrivacy = true },
                            conteinerColor = MaterialTheme.colorScheme.surface,
                            borderColor = MaterialTheme.colorScheme.surface
                        ) {

                            Text(
                                text = stringResource(Res.string.policy_privacy),
                                color = MaterialTheme.colorScheme.primary
                            )

                        }

                }

                    Spacer(Modifier.size(20.dp))

                    Row {

                        StyledOutlinedButton(
                            modifier = Modifier.fillMaxWidth(0.5f),
                            onClick = onDimissRequest,
                            borderColor = MaterialTheme.colorScheme.surface,
                            conteinerColor = MaterialTheme.colorScheme.surface
                        ) {
                            Text(
                                text = stringResource(Res.string.logout),
                                color = MaterialTheme.colorScheme.primary
                            )

                        }

                        StyledButton(
                            modifier = Modifier.fillMaxWidth(1f),
                            onClick = onConfirmRequest,
                            conteinerColor = MaterialTheme.colorScheme.primary
                        ) {
                            Text(
                                text = stringResource(Res.string.`continue`),
                                color = MaterialTheme.colorScheme.background
                            )

                        }

                    }
                }

            }

            if (redirectPolicyPrivacy){

                redirectPolicyPrivacy = false

                Redirect.PolicyPrivacy()

            }

            if (redirectTermsOfUse){

                redirectTermsOfUse = false

                Redirect.TermsOfUse()

            }

        }
    }

}

@Preview(showBackground = true)
@Composable
fun DialogPreview() {

    ContractsDialog(
        type = ContractsDialogType.TermsOfUse,
        onDimissRequest = {},
        onConfirmRequest = {}
    )

}