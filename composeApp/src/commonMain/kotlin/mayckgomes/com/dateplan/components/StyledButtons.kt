package mayckgomes.com.dateplan.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun StyledButton(
    onClick: () -> Unit,
    text: @Composable () -> Unit,
    conteinerColor: Color
) {

    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = conteinerColor
        ),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(55.dp)
    ){

        text()

    }

}

@Composable
fun StyledOutlinedButton(
    onClick: () -> Unit,
    text: @Composable () -> Unit,
    conteinerColor: Color,
    borderColor: Color
) {

    OutlinedButton(
        onClick = onClick,
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = conteinerColor
        ),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(2.dp, color = borderColor),
        modifier = Modifier
            .fillMaxWidth()
            .height(55.dp)
    ){

        text()

    }

}