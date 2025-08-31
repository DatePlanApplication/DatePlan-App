package mayckgomes.com.dateplan.domain.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.first
import mayckgomes.com.dateplan.domain.models.login.UserLoginRequest

class UserLoginRepository(
    private val repository: DataStore<Preferences>
){

    suspend fun getLoginData(): UserLoginRequest {

        val chaveEmail = stringPreferencesKey("email")
        val chaveSenha = stringPreferencesKey("senha")

        val dataStore = repository.data.first()

        return UserLoginRequest(
            email = if (dataStore[chaveEmail] == null) "" else dataStore[chaveEmail]!!,
            senha = if (dataStore[chaveSenha] == null) "" else dataStore[chaveSenha]!!
        )

    }

    suspend fun saveLoginData(email: String, senha: String) {

        val chaveEmail = stringPreferencesKey("email")
        val chaveSenha = stringPreferencesKey("senha")

        repository.edit { dataStore ->

            dataStore[chaveEmail] = email
            dataStore[chaveSenha] = senha

        }
    }

}