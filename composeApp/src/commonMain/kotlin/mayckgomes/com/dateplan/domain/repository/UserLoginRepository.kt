package mayckgomes.com.dateplan.domain.repository

import eu.anifantakis.lib.ksafe.KSafe
import eu.anifantakis.lib.ksafe.invoke
import mayckgomes.com.dateplan.domain.models.login.UserLoginRequest

class UserLoginRepository(
    val repository: KSafe
){

    private var emailByRepository by repository("")
    private var passwordByRepository by repository("")

    fun getLoginData(): UserLoginRequest {

        return UserLoginRequest(
            email = emailByRepository,
            senha = passwordByRepository
        )

    }

     fun saveLoginData(email: String, senha: String) {

         emailByRepository = email
         passwordByRepository = senha

    }

     fun clearLoginData(){

         emailByRepository = ""
         passwordByRepository = ""

    }

}