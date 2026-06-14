package mayckgomes.com.dateplan.domain.useCases.google

import mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults
import mayckgomes.com.dateplan.domain.models.auth.googleLogin.GoogleCredentials

expect class GoogleAuthCredentials {

    suspend fun getCredentials(): LoginResults<GoogleCredentials>

}