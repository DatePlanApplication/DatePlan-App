package mayckgomes.com.dateplan.domain.repository

import com.russhwolf.settings.Settings
import mayckgomes.com.dateplan.domain.models.login.UserLoginRequest

class UserLoginRepository(){

    val repository = Settings()

    private val email = repository.getString("email","")
    private val password = repository.getString("password","")

    fun getLoginData(): UserLoginRequest {

        return UserLoginRequest(
            email = email,
            senha = password
        )

    }

     fun saveLoginData(email: String, senha: String) {

        repository.putString("email",email)
        repository.putString("password",senha)

    }

     fun clearLoginData(){

        repository.putString("email","")
        repository.putString("password","")

    }

}