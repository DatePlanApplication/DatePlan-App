package mayckgomes.com.dateplan.components.homeListItem

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mayckgomes.com.dateplan.components.Icons.getCompromissosListIcons
import mayckgomes.com.dateplan.domain.models.compromisso.CompromissoResponse
import mayckgomes.com.dateplan.theme.theme.AppTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun HomeListItem(
    compromisso: CompromissoResponse,
    onClick: () -> Unit
){

    val iconsList = getCompromissosListIcons()
    
    AppTheme{

        Surface(
            color = MaterialTheme.colorScheme.onSurface,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .clickable{
                    onClick()
                }
                .fillMaxWidth()
        ) {

            Row (
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                
                Icon(
                    imageVector = iconsList[compromisso.idIcone],
                    modifier = Modifier.size(24.dp),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                
                Spacer(Modifier.size(9.dp))

                Column {

                    Text(
                        text = "${compromisso.data} - ${compromisso.hora}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Spacer(Modifier.size(9.dp))

                    Text(
                        text = compromisso.titulo,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(Modifier.size(9.dp))

                    Text(
                        text = compromisso.lugar,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

        }
    }

}

@Preview
@Composable
fun preview(){
    HomeListItem(
        CompromissoResponse(
            id = 0,
            data = "21/07/2025",
            hora = "10:02",
            lugar = "Shopping carlos",
            titulo = "Compras",
            descricao = "Compras",
            autor = "Mayck",
            idIcone = 0,
            idRelacionamento = 1
        ),
        onClick = {}
    )
}