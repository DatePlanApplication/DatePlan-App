package mayckgomes.com.dateplan.components.dialog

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.warning
import mayckgomes.com.dateplan.components.icons.Icons
import mayckgomes.com.dateplan.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.components.styledComponents.StyledOutlinedButton
import mayckgomes.com.dateplan.theme.theme.AppTheme
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Dialog(
    textTitle: String = stringResource(Res.string.warning),
    textMain: String,
    textDimiss: String,
    textConfirm: String,
    onDimissRequest: () -> Unit,
    onConfirmRequest: () -> Unit,
){

    AppTheme{
        BasicAlertDialog(onDismissRequest = {}) {

            Surface(
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.padding(12.dp)
            ) {

                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                    Spacer(Modifier.size(20.dp))

                    Icon(
                        imageVector = Icons.Warning,
                        contentDescription = "Warning",
                        tint = MaterialTheme.colorScheme.primary

                    )

                    Spacer(Modifier.size(20.dp))

                    Text(
                        text = textTitle,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(Modifier.size(20.dp))

                    Text(
                        text = textMain,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onBackground,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(Modifier.size(20.dp))

                    Row {

                        StyledOutlinedButton(
                            modifier = Modifier.fillMaxWidth(0.5f),
                            onClick = onDimissRequest,
                            borderColor = MaterialTheme.colorScheme.surface,
                            conteinerColor = MaterialTheme.colorScheme.surface
                        ) {
                            Text(
                                text = textDimiss,
                                color = MaterialTheme.colorScheme.primary
                            )

                        }

                        StyledButton(
                            modifier = Modifier.fillMaxWidth(1f),
                            onClick = onConfirmRequest,
                            conteinerColor = MaterialTheme.colorScheme.primary
                        ) {
                            Text(
                                text = textConfirm,
                                color = MaterialTheme.colorScheme.background
                            )

                        }

                    }
                }

            }

        }
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpleDialog(
    textMain: String,
    onConfirmRequest: () -> Unit,
){

    AppTheme{
        BasicAlertDialog(onDismissRequest = {}) {

            Surface(
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.padding(12.dp)
            ) {

                Column(horizontalAlignment = Alignment.CenterHorizontally) {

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

                    Text(
                        text = textMain,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onBackground,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(Modifier.size(20.dp))

                    Row {

                        StyledButton(
                            modifier = Modifier.fillMaxWidth(1f),
                            onClick = onConfirmRequest,
                            conteinerColor = MaterialTheme.colorScheme.primary
                        ) {
                            Text(
                                text = "Ok",
                                color = MaterialTheme.colorScheme.background
                            )

                        }

                    }
                }

            }

        }
    }

}

@Preview
@Composable
fun DialogPreview(){

    Dialog(
        textMain = "teste",
        textDimiss = "Cancelar",
        textConfirm = "Confirmar",
        onDimissRequest = {},
        onConfirmRequest = {}
    )

}