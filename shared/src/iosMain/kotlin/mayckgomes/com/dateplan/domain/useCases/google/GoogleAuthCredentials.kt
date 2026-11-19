package mayckgomes.com.dateplan.domain.useCases.google

import mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults
import mayckgomes.com.dateplan.domain.models.auth.googleLogin.GoogleCredentials

actual class GoogleAuthCredentials {

    // Login com Google ainda não existe no iOS. Antes lançava TODO() (NotImplementedError),
    // que derrubava o app ao tocar no botão; agora devolve erro tratado pela tela.
    actual suspend fun getCredentials(): LoginResults<GoogleCredentials> {
        return LoginResults.Error
    }
}
