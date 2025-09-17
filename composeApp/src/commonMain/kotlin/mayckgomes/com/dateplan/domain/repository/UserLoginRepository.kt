package mayckgomes.com.dateplan.domain.repository

import eu.anifantakis.lib.ksafe.KSafe
import eu.anifantakis.lib.ksafe.invoke
import mayckgomes.com.dateplan.domain.models.login.UserLoginRequest

class UserLoginRepository(
    private val repository: KSafe
){

    private val email by repository("")
    private val password by repository("")

    fun getLoginData(): UserLoginRequest {

        return UserLoginRequest(
            email = email,
            senha = password
        )

    }

    suspend fun saveLoginData(email: String, senha: String) {

        repository.put("email",email)
        repository.put("password",senha)

    }

    suspend fun clearLoginData(){

        repository.put("email","")
        repository.put("password","")

    }

}