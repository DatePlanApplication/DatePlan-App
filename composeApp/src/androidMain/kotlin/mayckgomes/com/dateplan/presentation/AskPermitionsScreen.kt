package mayckgomes.com.dateplan.presentation

import android.Manifest
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.R
import mayckgomes.com.dateplan.presentation.components.LogoImage
import mayckgomes.com.dateplan.presentation.components.icons.Icons
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.core.utils.tryEverySecond
import mayckgomes.com.dateplan.core.utils.verifyAlarmPermission
import mayckgomes.com.dateplan.core.utils.verifyNotificationPermission

@Composable
fun AskPermitionsScreen(
    goToMain: () -> Unit
){

    val context = LocalContext.current

    val scope = CoroutineScope(Dispatchers.IO)

    var allowedNotifications by rememberSaveable { mutableStateOf(false) }
    var allowedAlarms by rememberSaveable { mutableStateOf(false) }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) {}

    LaunchedEffect(Unit) {

        scope.launch{

            tryEverySecond(
                body = { verifyAlarmPermission(context) },
                onSucess = { allowedAlarms = true },
                onError = { allowedAlarms = false }
            )

        }

        scope.launch {

            tryEverySecond(
                body = { verifyNotificationPermission(context) },
                onSucess = { allowedNotifications = true },
                onError = { allowedNotifications = false }
            )

        }

    }

    AppTheme {

        Scaffold(

            floatingActionButton = {

                if (allowedAlarms && allowedNotifications) {

                    FloatingActionButton(
                        containerColor = MaterialTheme.colorScheme.background,
                        onClick = {

                            goToMain()

                        }) {

                        Icon(
                            imageVector = _root_ide_package_.mayckgomes.com.dateplan.presentation.components.icons.Icons.FowardArrow,
                            contentDescription = "next",
                            tint = MaterialTheme.colorScheme.primary
                        )

                    }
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

                _root_ide_package_.mayckgomes.com.dateplan.presentation.components.LogoImage()

                Spacer(Modifier.size(40.dp))

                Text(
                    text = stringResource(R.string.welcome_title)
                )

                Spacer(Modifier.size(30.dp))

                when{

                    Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU -> {
                        Text(
                            text = stringResource(R.string.welcome_msg1_option1),
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center
                        )
                    }

                    Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
                        Text(
                            text = stringResource(R.string.welcome_msg1_option2),
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(Modifier.size(30.dp))

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(25.dp)
                    ) {

                        Icon(
                            imageVector = _root_ide_package_.mayckgomes.com.dateplan.presentation.components.icons.Icons.Alarms,
                            contentDescription = "alarms",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(50.dp)
                        )

                        Column {
                            Text(
                                text = stringResource(R.string.welcome_msg2),
                                style = MaterialTheme.typography.bodyMedium,
                                textAlign = TextAlign.Center
                            )

                            Spacer(Modifier.size(30.dp))

                            Text(
                                text = stringResource(R.string.welcome_msg3),
                                style = MaterialTheme.typography.bodyMedium,
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    Spacer(Modifier.size(30.dp))


                    _root_ide_package_.mayckgomes.com.dateplan.presentation.components.styledComponents.StyledButton(
                        enable = !allowedAlarms,
                        conteinerColor = MaterialTheme.colorScheme.primary,
                        onClick = {

                            try {

                                val intent =
                                    Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM).apply {
                                        putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
                                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                    }

                                context.startActivity(intent)

                            } catch (_: ActivityNotFoundException) {

                                val intent = Intent(
                                    Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                                    Uri.fromParts("package", context.packageName, null)
                                ).apply {
                                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                }

                                context.startActivity(intent)

                            }

                        }) {

                        Text(
                            text = stringResource(R.string.redirect),
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.background
                        )

                    }

                    Spacer(Modifier.size(30.dp))

                    Text(
                        text = if (allowedAlarms) stringResource(R.string.allowed) else stringResource(R.string.not_allowed),
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (allowedAlarms) Color.Green else MaterialTheme.colorScheme.primary
                    )

                    Spacer(Modifier.size(30.dp))
                }

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU){

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(25.dp)
                    ) {

                        Icon(
                            imageVector = _root_ide_package_.mayckgomes.com.dateplan.presentation.components.icons.Icons.Notifications,
                            contentDescription = "notifications",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(50.dp)
                        )

                        Text(
                            text = stringResource(R.string.welcome_msg4),
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(Modifier.size(30.dp))

                    _root_ide_package_.mayckgomes.com.dateplan.presentation.components.styledComponents.StyledButton(
                        enable = !allowedNotifications,
                        conteinerColor = MaterialTheme.colorScheme.primary,
                        onClick = {

                            if (!verifyNotificationPermission(context)) {
                                launcher.launch(Manifest.permission.POST_NOTIFICATIONS)
                            }

                        }) {

                        Text(
                            text = stringResource(R.string.redirect),
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.background
                        )

                    }

                    Spacer(Modifier.size(30.dp))

                    Text(
                        text = if (allowedNotifications) stringResource(R.string.allowed) else stringResource(R.string.not_allowed),
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (allowedNotifications) Color.Green else MaterialTheme.colorScheme.primary
                    )

                    Spacer(Modifier.size(30.dp))

                }
            }
        }


    }



}

@RequiresApi(Build.VERSION_CODES.S)
@Preview
@Composable
fun NotificationAlarmPreview(){
}