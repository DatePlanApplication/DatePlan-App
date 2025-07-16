package mayckgomes.com.dateplan.presentation.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.FloatingActionButtonElevation
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mayckgomes.com.dateplan.components.Icons
import mayckgomes.com.dateplan.theme.theme.AppTheme

@Composable
fun HomeScreen(){

    AppTheme {

        Scaffold(
            modifier = Modifier.fillMaxSize(),

            floatingActionButton = {

                FloatingActionButton(
                    onClick = {},
                    containerColor = MaterialTheme.colorScheme.background,
                    modifier = Modifier.padding(end = 24.dp)
                ){

                    Icon(
                        imageVector = Icons.Add,
                        contentDescription = "add compromisso",
                        tint = MaterialTheme.colorScheme.primary
                    )

                }

            }

        ) { paddingValues ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 24.dp)
            ){

                Text(
                    text = "Compromissos",
                    style = MaterialTheme.typography.titleLarge
                )

            }

        }

    }

}