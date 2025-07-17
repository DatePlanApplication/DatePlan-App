package mayckgomes.com.dateplan.domain.models

enum class LoginResult {
    None,Fail,Sucess
}

fun LoginResult.isFail() = this == LoginResult.Fail
fun LoginResult.isSucess() = this == LoginResult.Sucess
fun LoginResult.isNone() = this == LoginResult.None