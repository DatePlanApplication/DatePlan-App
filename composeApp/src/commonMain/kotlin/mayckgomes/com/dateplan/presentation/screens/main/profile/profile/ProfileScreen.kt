package mayckgomes.com.dateplan.presentation.screens.main.profile.profile

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources._1_hour_before
import dateplan.composeapp.generated.resources._2_hour_before
import dateplan.composeapp.generated.resources._30_minutes_before
import dateplan.composeapp.generated.resources.about_app
import dateplan.composeapp.generated.resources.app_preferences
import dateplan.composeapp.generated.resources.are_you_sure
import dateplan.composeapp.generated.resources.cancel
import dateplan.composeapp.generated.resources.change_password
import dateplan.composeapp.generated.resources.dark
import dateplan.composeapp.generated.resources.delete_account
import dateplan.composeapp.generated.resources.delete_account_question
import dateplan.composeapp.generated.resources.delete_user_error
import dateplan.composeapp.generated.resources.edit_name
import dateplan.composeapp.generated.resources.error
import dateplan.composeapp.generated.resources.hello
import dateplan.composeapp.generated.resources.id
import dateplan.composeapp.generated.resources.light
import dateplan.composeapp.generated.resources.logout
import dateplan.composeapp.generated.resources.privacy_policy_txt2
import dateplan.composeapp.generated.resources.privacy_security
import dateplan.composeapp.generated.resources.profile
import dateplan.composeapp.generated.resources.show_notifications
import dateplan.composeapp.generated.resources.show_notifications_text
import dateplan.composeapp.generated.resources.system
import dateplan.composeapp.generated.resources.theme
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.core.utils.CopyFun
import mayckgomes.com.dateplan.core.utils.OpenUrl
import mayckgomes.com.dateplan.presentation.components.ads.AdsBanner
import mayckgomes.com.dateplan.presentation.components.ads.AdsId
import mayckgomes.com.dateplan.presentation.components.dialog.dialog.Dialog
import mayckgomes.com.dateplan.presentation.components.dialog.simpleDialog.SimpleDialog
import mayckgomes.com.dateplan.presentation.components.icons.Icons
import mayckgomes.com.dateplan.presentation.components.settingsItem.SettingsItem
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledOutlinedButton
import mayckgomes.com.dateplan.presentation.screens.main.profile.settings.changePassword.ChangePasswordScreen
import mayckgomes.com.dateplan.presentation.screens.main.profile.settings.editName.EditNameScreen
import mayckgomes.com.dateplan.presentation.screens.main.profile.settings.notifications.NotificationsScreen
import mayckgomes.com.dateplan.presentation.screens.main.profile.settings.theme.ThemeScreen
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    logout: () -> Unit,
    aboutApp: () -> Unit
) {

    val viewModel: ProfileViewmodel = koinViewModel()

    val user by viewModel.user.collectAsStateWithLifecycle()

    val isOnline by viewModel.isOnline.collectAsStateWithLifecycle()

    val needCopy by viewModel.needCopy.collectAsStateWithLifecycle()

    val actualTheme by viewModel.actualTheme.collectAsStateWithLifecycle()
    val actualTime by viewModel.actualTime.collectAsStateWithLifecycle()

    val showEditNameBottomSheet by viewModel.showEditNameBottomSheet.collectAsStateWithLifecycle()
    val showChangePasswordBottomSheet by viewModel.showChangePasswordBottomSheet.collectAsStateWithLifecycle()
    val showNotificationsBottomSheet by viewModel.showNotificationsBottomSheet.collectAsStateWithLifecycle()
    val showThemeBottomSheet by viewModel.showThemeBottomSheet.collectAsStateWithLifecycle()
    val showPolicyPrivacy by viewModel.showPolicyPrivacy.collectAsStateWithLifecycle()

    val showDeleteMsg1 by viewModel.showDeleteMsg1.collectAsStateWithLifecycle()
    val showDeleteMsg2 by viewModel.showDeleteMsg2.collectAsStateWithLifecycle()
    val showErrorMsg by viewModel.showDeleteError.collectAsStateWithLifecycle()
    val showUserDeleteError by viewModel.showDeleteUserRelationshipError.collectAsStateWithLifecycle()

    AppTheme {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 24.dp, end = 24.dp)
                .verticalScroll(rememberScrollState())
        ) {

            if ((user.plan == "gratis" || user.plan == "Free") && isOnline) {
                AdsBanner(
                    idAndroid = AdsId.profile,
                    idIos = null,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(10.dp))
            } else {
                Spacer(Modifier.size(40.dp))
            }

            Text(
                text = stringResource(Res.string.profile),
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(Modifier.height(20.dp))

            Text(
                text = "${stringResource(Res.string.hello)} ${user.name} 👋",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)

            )

            Spacer(Modifier.height(25.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "${stringResource(Res.string.id)} ${user.publicId}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )


                IconButton(
                    onClick = {
                        viewModel.needCopyTrue()
                    }
                ) {

                    Icon(
                        imageVector = Icons.Copy,
                        contentDescription = "copy Id",
                        tint = MaterialTheme.colorScheme.primary
                    )

                }

            }

            Spacer(Modifier.height(30.dp))

            SettingsItem(
                enabled = isOnline,
                onClick = {
                    viewModel.setShowEditNameBottomSheet(true)
                },
                icon = {
                    Icon(
                        imageVector = Icons.Person,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                title = {
                    Text(
                        text = stringResource(Res.string.edit_name),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            )

            Spacer(Modifier.height(12.dp))

            SettingsItem(
                enabled = isOnline,
                onClick = {
                    viewModel.setShowChangePasswordBottomSheet(true)
                },
                icon = {
                    Icon(
                        imageVector = Icons.Password,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                title = {
                    Text(
                        text = stringResource(Res.string.change_password),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            )

            Spacer(Modifier.height(30.dp))

            Text(
                text = stringResource(Res.string.show_notifications_text),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(Modifier.height(12.dp))

            SettingsItem(
                enabled = isOnline,
                onClick = { viewModel.setShowNotificationsBottomSheet(true) },
                icon = {
                    Icon(
                        imageVector = Icons.Notifications,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                title = {
                    Text(
                        text = stringResource(Res.string.show_notifications),
                        style = MaterialTheme.typography.bodySmall
                    )
                },
                optionText = {

                    Text(
                        text = when (actualTime) {

                            0 -> stringResource(Res.string._2_hour_before)
                            1 -> stringResource(Res.string._1_hour_before)
                            2 -> stringResource(Res.string._30_minutes_before)

                            else -> stringResource(Res.string._2_hour_before)

                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                }
            )

            Spacer(Modifier.height(30.dp))

            Text(
                text = stringResource(Res.string.app_preferences),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(Modifier.height(12.dp))

            SettingsItem(
                enabled = true,
                onClick = { viewModel.setShowThemeBottomSheet(true) },
                icon = {
                    Icon(
                        imageVector = Icons.Theme,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                title = {
                    Text(
                        text = stringResource(Res.string.theme),
                        style = MaterialTheme.typography.bodySmall
                    )
                },
                optionText = {
                    Text(
                        text = when (actualTheme.name) {

                            "Light" -> stringResource(Res.string.light)
                            "Dark" -> stringResource(Res.string.dark)
                            "System" -> stringResource(Res.string.system)

                            else -> stringResource(Res.string.system)

                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            )

            Spacer(Modifier.height(30.dp))

            Text(
                text = stringResource(Res.string.privacy_security),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(Modifier.height(12.dp))

            SettingsItem(
                enabled = isOnline,
                onClick = { viewModel.setShowPolicyPrivacy(true) },
                icon = {
                    Icon(
                        imageVector = Icons.Policy,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                title = {
                    Text(
                        text = stringResource(Res.string.privacy_policy_txt2),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            )

            Spacer(Modifier.height(12.dp))

            SettingsItem(
                onClick = { aboutApp() },
                icon = {
                    Icon(
                        imageVector = Icons.Heart,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                title = {
                    Text(
                        text = stringResource(Res.string.about_app),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            )

            Spacer(Modifier.height(30.dp))

            AnimatedVisibility (isOnline) {

                StyledOutlinedButton(
                    onClick = {

                        viewModel.logout {
                            logout()
                        }

                    },
                    conteinerColor = MaterialTheme.colorScheme.background,
                    borderColor = MaterialTheme.colorScheme.primary,
                    enable = isOnline,
                    text = {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(15.dp)
                        ) {

                            Icon(
                                imageVector = Icons.Logout,
                                contentDescription = "logout",
                                tint = MaterialTheme.colorScheme.primary
                            )

                            Text(
                                text = stringResource(Res.string.logout),
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                )

            }

            Spacer(Modifier.height(30.dp))

            AnimatedVisibility(isOnline){

                TextButton(
                    enabled = isOnline,
                    onClick = { viewModel.setShowDeleteMsg1(true) },
                    modifier = Modifier
                        .fillMaxWidth()
                ) {

                    Text(
                        text = stringResource(Res.string.delete_account),
                        color = MaterialTheme.colorScheme.primary
                    )

                }
            }

        }

        if (needCopy) {

            CopyFun(user.publicId)

            viewModel.needCopyFalse()

        }

        if (showEditNameBottomSheet) {

            ModalBottomSheet(
                onDismissRequest = { viewModel.setShowEditNameBottomSheet(false) },
                containerColor = MaterialTheme.colorScheme.background,
            ) {

                EditNameScreen()

            }

        }

        if (showChangePasswordBottomSheet) {

            ModalBottomSheet(
                onDismissRequest = { viewModel.setShowChangePasswordBottomSheet(false) },
                containerColor = MaterialTheme.colorScheme.background,
            ) {

                ChangePasswordScreen(
                    logout = logout
                )

            }

        }

        if (showNotificationsBottomSheet) {

            ModalBottomSheet(
                onDismissRequest = { viewModel.setShowNotificationsBottomSheet(false) },
                containerColor = MaterialTheme.colorScheme.background
            ) {

                NotificationsScreen()

            }

        }

        if (showThemeBottomSheet) {

            ModalBottomSheet(
                onDismissRequest = { viewModel.setShowThemeBottomSheet(false) },
                containerColor = MaterialTheme.colorScheme.background,
            ) {

                ThemeScreen()

            }

        }

        if (showPolicyPrivacy) {

            viewModel.setShowPolicyPrivacy(false)

            OpenUrl("https://dateplanapp.netlify.app/policy-privacy")
        }

        if (showDeleteMsg1) {

            Dialog(
                textTitle = stringResource(Res.string.delete_account),
                textMain = stringResource(Res.string.delete_account_question),
                textDimiss = stringResource(Res.string.cancel),
                textConfirm = stringResource(Res.string.delete_account),
                onDimissRequest = { viewModel.setShowDeleteMsg1(false) },
                onConfirmRequest = {

                    viewModel.setShowDeleteMsg1(false)

                    viewModel.setShowDeleteMsg2(true)

                }
            )

        }

        if (showDeleteMsg2) {

            Dialog(
                textTitle = stringResource(Res.string.delete_account),
                textMain = stringResource(Res.string.are_you_sure),
                textDimiss = stringResource(Res.string.cancel),
                textConfirm = stringResource(Res.string.delete_account),
                onDimissRequest = { viewModel.setShowDeleteMsg2(false) },
                onConfirmRequest = {

                    viewModel.setShowDeleteMsg2(false)

                    viewModel.deleteUser { logout() }

                }
            )

        }

        if (showErrorMsg) {

            SimpleDialog(
                textMain = stringResource(Res.string.error),
                onConfirmRequest = { viewModel.setShowDeleteError(false) }
            )

        }

        if (showUserDeleteError) {

            SimpleDialog(
                textMain = stringResource(Res.string.delete_user_error),
                onConfirmRequest = { viewModel.setShowDeleteUserRelationshipError(false) }
            )

        }

    }

}