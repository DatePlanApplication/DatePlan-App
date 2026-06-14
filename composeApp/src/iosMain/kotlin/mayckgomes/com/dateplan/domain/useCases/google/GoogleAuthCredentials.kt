package mayckgomes.com.dateplan.domain.useCases.google

import mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults
import mayckgomes.com.dateplan.domain.models.auth.googleLogin.GoogleCredentials

actual class GoogleAuthCredentials {

    actual suspend fun getCredentials(): LoginResults<GoogleCredentials> {
        TODO("Not yet implemented")
    }
}