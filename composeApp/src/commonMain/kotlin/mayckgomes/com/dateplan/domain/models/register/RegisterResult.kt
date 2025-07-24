package mayckgomes.com.dateplan.domain.models.register

enum class RegisterResult {
    None, Fail, Sucess
}

fun RegisterResult.isSucess() = this == RegisterResult.Sucess
fun RegisterResult.isFail() = this == RegisterResult.Fail
fun RegisterResult.isNone() = this == RegisterResult.None