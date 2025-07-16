package mayckgomes.com.dateplan.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Dialog(
    onDimissRequest: () -> Unit,
    text: String
){

    BasicAlertDialog(onDismissRequest = {}){

        Surface {

            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                Text("Atenção!")
                Text(text)
            }

        }

    }

}