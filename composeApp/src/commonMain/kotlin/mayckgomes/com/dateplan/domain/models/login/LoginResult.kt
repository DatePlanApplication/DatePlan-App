package mayckgomes.com.dateplan.domain.models.login

enum class LoginResult {
    None, Fail ,Sucess , Conflit
}

fun LoginResult.isFail() = this == LoginResult.Fail
fun LoginResult.isSucess() = this == LoginResult.Sucess
fun LoginResult.isConflited() = this == LoginResult.Conflit
fun LoginResult.isNone() = this == LoginResult.None