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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mayckgomes.com.dateplan.R
import mayckgomes.com.dateplan.components.LogoImage
import mayckgomes.com.dateplan.components.icons.Icons
import mayckgomes.com.dateplan.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.theme.theme.AppTheme
import mayckgomes.com.dateplan.utils.verifyAlarmPermission
import mayckgomes.com.dateplan.utils.verifyNotificationPermission

@Composable
fun AskPermitionsScreen(
    goToMain: () -> Unit
){

    val context = LocalContext.current

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) {}
    AppTheme {

        Scaffold(

            floatingActionButton = {

                FloatingActionButton(
                    containerColor = MaterialTheme.colorScheme.background,
                    onClick = {

                        val canScheduleAlarms = verifyAlarmPermission(context)
                        val canCreateNotifications = verifyNotificationPermission(context)

                    if (canScheduleAlarms && canCreateNotifications){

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
                    text = stringResource(R.string.welcome_title)
                )

                Spacer(Modifier.size(30.dp))

                Text(
                    text = stringResource(R.string.welcome_msg1),
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.size(30.dp))

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(25.dp)
                    ) {

                        Icon(
                            imageVector = Icons.Alarms,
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


                    StyledButton(
                        enable = true,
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
                }

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU){

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(25.dp)
                    ) {

                        Icon(
                            imageVector = Icons.Notifications,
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

                    StyledButton(
                        enable = true,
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