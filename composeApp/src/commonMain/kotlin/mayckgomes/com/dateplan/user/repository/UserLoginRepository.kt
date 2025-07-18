package mayckgomes.com.dateplan.user.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.first
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.model.UserModel

class UserLoginRepository(
    private val repository: DataStore<Preferences>
){

    suspend fun getLoginData(): UserModel {

        val userIdKey = intPreferencesKey("id")
        val userNameKey = stringPreferencesKey("name")
        val userTokenKey = stringPreferencesKey("token")
        val userRelationshipkey = intPreferencesKey("idRelationship")
        val userPlankey = stringPreferencesKey("plan")

        val dataStore = repository.data.first()

        return UserModel(
            id = dataStore[userIdKey],
            nome = dataStore[userNameKey],
            token = dataStore[userTokenKey],
            idRelacionamento = dataStore[userRelationshipkey],
            plano = dataStore[userPlankey]
        )

    }

    suspend fun saveLoginData(user: UserModel) {

        val userIdKey = intPreferencesKey("id")
        val userNameKey = stringPreferencesKey("name")
        val userTokenKey = stringPreferencesKey("token")
        val userRelationshipkey = intPreferencesKey("idRelationship")
        val userPlankey = stringPreferencesKey("plan")

        repository.edit { dataStore ->
            dataStore[userIdKey] = user.id!!
            dataStore[userNameKey] = user.nome!!
            dataStore[userTokenKey] = user.token!!
            dataStore[userPlankey] = user.plano!!

            if (user.idRelacionamento == null){
                dataStore.remove(userRelationshipkey)
            } else {
                dataStore[userRelationshipkey] = user.idRelacionamento
            }
        }
    }

}