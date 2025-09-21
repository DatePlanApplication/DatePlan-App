package mayckgomes.com.dateplan.presentation

import android.content.Intent
import android.os.Build
import android.provider.Settings
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mayckgomes.com.dateplan.App
import mayckgomes.com.dateplan.components.LogoImage
import mayckgomes.com.dateplan.components.icons.Icons
import mayckgomes.com.dateplan.theme.theme.AppTheme
import mayckgomes.com.dateplan.utils.verifyAlarmPermission


@Composable
fun NotificationAlarmScreen(
    goToMain: () -> Unit
){

    val context = LocalContext.current

    AppTheme {

        Scaffold(

            floatingActionButton = {

                FloatingActionButton(
                    containerColor = MaterialTheme.colorScheme.background,
                    onClick = {

                    val canScheduleAlarms = verifyAlarmPermission(context)

                    if (canScheduleAlarms){

                        goToMain()

                    }

                }) {

                    Icon(
                        imageVector = Icons.FowardArrow,
                        contentDescription = "next",
                        tint = MaterialTheme.colorScheme.primary
                    )

                }

            }

        ) { paddingValues ->

            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .padding(24.dp)
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                LogoImage()

                Spacer(Modifier.size(40.dp))

                Text(
                    text = "Seja bem-vindo ao DatePlan!"
                )

                Spacer(Modifier.size(30.dp))

                Text(
                    text = "Para desfrutar de todas as funcionalidades do app, você precisa autorizar o app a criar alarmes, nas configurações do seu dispositivo",
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.size(30.dp))

                Text(
                    text = "Clique em Redirecionar, para ir diretamente as configurações",
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.size(30.dp))

                Text(
                    text = "Em seguida, autorize o DatePlan a definir Alarmes e Lembretes.",
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.size(30.dp))

                TextButton(onClick = {

                    val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM).apply {
                        putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                    context.startActivity(intent)

                }) {

                    Text(
                        text = "Redirecionar",
                        style = MaterialTheme.typography.titleMedium
                    )

                }
            }
        }

    }

}

@RequiresApi(Build.VERSION_CODES.S)
@Preview
@Composable
fun NotificationAlarmPreview(){
    NotificationAlarmScreen({})
}