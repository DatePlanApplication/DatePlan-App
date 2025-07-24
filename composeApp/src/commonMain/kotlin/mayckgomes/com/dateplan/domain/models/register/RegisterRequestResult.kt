package mayckgomes.com.dateplan.domain.models.register

enum class RegisterRequestResult {
    None, Fail, Sucess, Conflit
}

fun RegisterRequestResult.isSucess() = this == RegisterRequestResult.Sucess
fun RegisterRequestResult.isFail() = this == RegisterRequestResult.Fail
fun RegisterRequestResult.isConflited() = this == RegisterRequestResult.Conflit