package mayckgomes.com.dateplan.presentation.screens.main.profile.aboutApp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutAppScreen(
    back: () -> Unit
){

    val viewmodel: AboutAppViewmodel = koinViewModel()

    val goToBugReport by viewmodel.goToBugReport.collectAsStateWithLifecycle()
    val goToFeedbackForm by viewmodel.goFeedbackForm.collectAsStateWithLifecycle()

    AppTheme {

        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
                    title = {LogoImage()},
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

                Spacer(Modifier.size(25.dp))

                Text("App version: ${viewmodel.getVersion()}")

                Spacer(Modifier.size(25.dp))

                Text("Build code: ${viewmodel.getBuildCode()}")

                Spacer(Modifier.size(25.dp))

                StyledButton(
                    onClick = { viewmodel.setgoToBugReport(true) },
                    conteinerColor = MaterialTheme.colorScheme.primary,
                    text = {
                        Text(
                            text = "Bug Report",
                            color = MaterialTheme.colorScheme.background
                        )
                    }
                )

                Spacer(Modifier.size(25.dp))

                StyledButton(
                    onClick = { viewmodel.setgoFeedbackForm(true) },
                    conteinerColor = MaterialTheme.colorScheme.primary,
                    text = {
                        Text(
                            text = "Feedback",
                            color = MaterialTheme.colorScheme.background
                        )
                    }
                )

            }
        }

        if (goToBugReport){

            Redirect.BugReport()
            viewmodel.setgoToBugReport(false)

        }

        if (goToFeedbackForm){

            Redirect.Feedback()
            viewmodel.setgoFeedbackForm(false)

        }



    }

}