package mayckgomes.com.dateplan.presentation.components.styledComponents

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import mayckgomes.com.dateplan.core.theme.theme.AppTheme

@Composable
fun StyledTextfield(
    value: String,
    onValueChange: (String) -> Unit,
    enable: Boolean = true,
    label: String = "",
    singleLine: Boolean = true,
    trailingIcon: (@Composable () -> Unit)? = null,
    leadingIcon: (@Composable () -> Unit)? = null,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    isError: Boolean = false,
    errorText: String = "",
    modifier: Modifier = Modifier,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default

) {
    AppTheme {
        Column {
            OutlinedTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = modifier
                    .fillMaxWidth(),
                enabled = enable,
                singleLine = singleLine,
                isError = isError,
                placeholder = {
                    Text(
                        text = label,
                        color = MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.bodyMedium
                    )
                },
                shape = RoundedCornerShape(12.dp),
                trailingIcon = trailingIcon,
                leadingIcon = leadingIcon,
                visualTransformation = visualTransformation,
                textStyle = MaterialTheme.typography.bodySmall,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.onBackground,
                    unfocusedBorderColor = MaterialTheme.colorScheme.onBackground
                ),
                keyboardActions = keyboardActions,
                keyboardOptions = keyboardOptions
            )

            AnimatedVisibility(isError) {

                Column {
                    Spacer(Modifier.height(5.dp))

                    Text(
                        text = errorText,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Red
                    )
                }

            }

        }
    }
}