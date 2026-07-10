package mayckgomes.com.dateplan.domain.useCases.google

import android.content.Context
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialCancellationException
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.tasks.await
import kotlinx.io.IOException
import mayckgomes.com.dateplan.core.error.errorHandler.ErrorHandler
import mayckgomes.com.dateplan.core.utils.AppConfig
import mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults
import mayckgomes.com.dateplan.domain.models.auth.googleLogin.GoogleCredentials
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

actual class GoogleAuthCredentials: KoinComponent {

    private val context by inject<Context>()
    private val errorHandler by inject<ErrorHandler>()
    private val appConfig by inject<AppConfig>()

    private val firebaseAuth = FirebaseAuth.getInstance()
    private val credentialManager = CredentialManager.create(context)
    private val webClientId = appConfig.idWebClient

    actual suspend fun getCredentials(): LoginResults<GoogleCredentials> {

        return try {

            val googleIdOption = GetGoogleIdOption.Builder()
                .setFilterByAuthorizedAccounts(false) // true = só contas já usadas
                .setServerClientId(webClientId)
                .build()

            val request = GetCredentialRequest.Builder()
                .addCredentialOption(googleIdOption)
                .build()

            // 2. Exibe o bottom-sheet nativo do Android
            val result = credentialManager.getCredential(context, request)
            val credential = result.credential

            // 3. Extrai o ID Token
            val googleIdTokenCredential = GoogleIdTokenCredential
                .createFrom(credential.data)
            val idToken = googleIdTokenCredential.idToken

            // 4. Autentica no Firebase
            val firebaseCredential = GoogleAuthProvider.getCredential(idToken, null)
            val authResult = firebaseAuth
                .signInWithCredential(firebaseCredential)
                .await()

            val firebaseIdToken = authResult.user!!.getIdToken(false).await().token!!

            LoginResults.Sucess(
                GoogleCredentials(
                    id = authResult.user!!.uid,
                    name = authResult.user!!.displayName ?: "User",
                    email = authResult.user!!.email ?: authResult.user!!.uid,
                    token = firebaseIdToken
                )
            )

        } catch (_: IOException) {

            LoginResults.Offline

        } catch (_: GetCredentialCancellationException){

            LoginResults.Error

        } catch (e: Exception){

            errorHandler.handle(e)

            println("=====================")
            println(e.stackTraceToString())
            println("=====================")

            LoginResults.Error

        }

    }
}