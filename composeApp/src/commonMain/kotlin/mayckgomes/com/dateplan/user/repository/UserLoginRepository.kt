package mayckgomes.com.dateplan.user.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.first
import mayckgomes.com.dateplan.user.UserClass

class UserLoginRepository(
    private val repository: DataStore<Preferences>,
    private val user: UserClass
){

    suspend fun getLoginData(): Map<String, String?> {

        val userNameKey = stringPreferencesKey("name")
        val userEmailKey = stringPreferencesKey("email")
        val userPasswordkey = stringPreferencesKey("password")

        val dataStore = repository.data.first()

        val userName = dataStore[userNameKey]
        val userEmail = dataStore[userEmailKey]
        val userPassword = dataStore[userPasswordkey]

        return mapOf(
            "nome" to userName,
            "email" to userEmail,
            "senha" to userPassword,
        )
    }

    suspend fun saveLoginData(
        name: String,
        email: String,
        password: String
    ) {

        val userNameKey = stringPreferencesKey("name")
        val userEmailKey = stringPreferencesKey("email")
        val userPasswordkey = stringPreferencesKey("password")

        repository.edit {
            it[userNameKey] = name
            it[userEmailKey] = email
            it[userPasswordkey] = password
        }
    }

}