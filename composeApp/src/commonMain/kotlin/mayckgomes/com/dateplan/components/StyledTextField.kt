package mayckgomes.com.dateplan.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MovableContent
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import mayckgomes.com.dateplan.theme.theme.AppTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun StyledTextfield(
    value: String,
    onValueChange: (String) -> Unit,
    enable: Boolean = true,
    label: String = "",
    trailingIcon: (@Composable () -> Unit)? = null,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    modifier: Modifier = Modifier
){
    AppTheme {
         OutlinedTextField(
             value = value,
             onValueChange = onValueChange,
             modifier = modifier
                 .fillMaxWidth(),
             enabled = enable,
             placeholder = {
                 Text(
                     text = label,
                     color = MaterialTheme.colorScheme.onSurface,
                     style = MaterialTheme.typography.bodyMedium
                 )
             },
             shape = RoundedCornerShape(12.dp),
             trailingIcon = trailingIcon,
             visualTransformation = visualTransformation,
             textStyle = MaterialTheme.typography.bodySmall
         )
     }
}