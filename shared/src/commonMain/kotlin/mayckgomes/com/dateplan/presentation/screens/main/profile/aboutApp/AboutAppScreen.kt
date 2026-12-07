package mayckgomes.com.dateplan.presentation.screens.main.profile.aboutApp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.core.utils.Redirect
import mayckgomes.com.dateplan.presentation.components.LogoImage
import mayckgomes.com.dateplan.presentation.components.icons.Icons
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledOutlinedButton
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutAppScreen(
    back: () -> Unit
){

    val viewmodel: AboutAppViewmodel = koinViewModel()

    val goToBugReport by viewmodel.goToBugReport.collectAsStateWithLifecycle()
    val goToGitHub by viewmodel.goToGitHub.collectAsStateWithLifecycle()
    val goToFeedbackForm by viewmodel.goFeedbackForm.collectAsStateWithLifecycle()

    AppTheme {

        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
                    title = {},
                    navigationIcon = {
                        IconButton(
                            onClick = { back() }
                        ) {

                            Icon(
                                imageVector = Icons.BackArrow,
                                contentDescription = "back"
                            )

                        }
                    }
                )
            }
        ){ padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                LogoImage()

                Spacer(Modifier.size(50.dp))

                Text("App version: ${viewmodel.getVersion()}")

                Spacer(Modifier.size(25.dp))

                Text("Build code: ${viewmodel.getBuildCode()}")

                Spacer(Modifier.size(25.dp))

                StyledOutlinedButton(
                    onClick = { viewmodel.setgoToGitHub(true) },
                    conteinerColor = MaterialTheme.colorScheme.background,
                    borderColor = MaterialTheme.colorScheme.primary,
                    text = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ){
                            Text(
                                text = "Open on GitHub",
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(Modifier.size(5.dp))
                            Icon(
                                imageVector = Icons.GitHub,
                                contentDescription = "GitHub",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                )

                Spacer(Modifier.size(25.dp))

                StyledOutlinedButton(
                    onClick = { viewmodel.setgoToBugReport(true) },
                    conteinerColor = MaterialTheme.colorScheme.background,
                    borderColor = MaterialTheme.colorScheme.primary,
                    text = {
                        Text(
                            text = "Bug Report",
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                )

                Spacer(Modifier.size(25.dp))

                StyledOutlinedButton(
                    onClick = { viewmodel.setgoFeedbackForm(true) },
                    conteinerColor = MaterialTheme.colorScheme.background,
                    borderColor = MaterialTheme.colorScheme.primary,
                    text = {
                        Text(
                            text = "Feedback",
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                )

            }
        }

        if (goToBugReport){

            Redirect.BugReport()
            viewmodel.setgoToBugReport(false)

        }

        if (goToGitHub){

            Redirect.GitHub()
            viewmodel.setgoToGitHub(false)

        }

        if (goToFeedbackForm){

            Redirect.Feedback()
            viewmodel.setgoFeedbackForm(false)

        }



    }

}