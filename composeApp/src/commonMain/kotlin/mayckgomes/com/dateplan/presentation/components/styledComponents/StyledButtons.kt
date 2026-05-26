package mayckgomes.com.dateplan.presentation.components.styledComponents

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun StyledButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    enable: Boolean = true,
    conteinerColor: Color,
    text: @Composable () -> Unit
) {

    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = conteinerColor
        ),
        shape = RoundedCornerShape(12.dp),
        enabled = enable,
        modifier = modifier
            .fillMaxWidth()
            .height(55.dp)
    ) {

        text()

    }

}

@Composable
fun StyledOutlinedButton(
    onClick: () -> Unit,
    enable: Boolean = true,
    modifier: Modifier = Modifier,
    conteinerColor: Color,
    borderColor: Color,
    text: @Composable () -> Unit
) {

    OutlinedButton(
        enabled = enable,
        onClick = onClick,
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = conteinerColor
        ),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(2.dp, color = borderColor),
        modifier = modifier
            .fillMaxWidth()
            .height(55.dp)
    ) {

        text()

    }

}