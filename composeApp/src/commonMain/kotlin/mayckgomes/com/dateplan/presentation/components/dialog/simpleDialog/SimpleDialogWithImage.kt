package mayckgomes.com.dateplan.presentation.components.dialog.simpleDialog

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.help
import dateplan.composeapp.generated.resources.warning
import mayckgomes.com.dateplan.presentation.components.icons.Icons
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpleDialogWithImage(
    textMain: String,
    image: Painter,
    onClickImage: () -> Unit = {},
    onConfirmRequest: () -> Unit,
    type: mayckgomes.com.dateplan.presentation.components.dialog.simpleDialog.SimpleDialogTypes = _root_ide_package_.mayckgomes.com.dateplan.presentation.components.dialog.simpleDialog.SimpleDialogTypes.Warning
){

    AppTheme{

        BasicAlertDialog(onDismissRequest = {}) {

            Surface(
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.padding(12.dp)
            ) {

                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                    Spacer(Modifier.size(20.dp))

                    if (type == _root_ide_package_.mayckgomes.com.dateplan.presentation.components.dialog.simpleDialog.SimpleDialogTypes.Warning){
                        Icon(
                            imageVector = _root_ide_package_.mayckgomes.com.dateplan.presentation.components.icons.Icons.Warning,
                            contentDescription = "Warning",
                            tint = MaterialTheme.colorScheme.primary

                        )

                        Spacer(Modifier.size(20.dp))

                        Text(
                            text = stringResource(Res.string.warning),
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    } else {

                        Icon(
                            imageVector = _root_ide_package_.mayckgomes.com.dateplan.presentation.components.icons.Icons.Help,
                            contentDescription = "help",
                            tint = MaterialTheme.colorScheme.primary

                        )

                        Spacer(Modifier.size(20.dp))

                        Text(
                            text = stringResource(Res.string.help),
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                    }

                    Spacer(Modifier.size(20.dp))

                    Text(
                        text = textMain,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onBackground,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(Modifier.size(20.dp))

                    Image(
                        painter = image,
                        contentDescription = "image",
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .clickable{

                                onClickImage()

                            }
                    )

                    Spacer(Modifier.size(20.dp))

                    Row {

                        _root_ide_package_.mayckgomes.com.dateplan.presentation.components.styledComponents.StyledButton(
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