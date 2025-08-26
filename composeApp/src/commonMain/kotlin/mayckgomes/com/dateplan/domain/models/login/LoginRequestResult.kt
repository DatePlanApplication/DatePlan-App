package mayckgomes.com.dateplan.domain.models.login

enum class LoginRequestResult {
    None, Sucess, NotFound, Fail, Offline
}

fun LoginRequestResult.isSucess() = this == LoginRequestResult.Sucess
fun LoginRequestResult.isNotFound() = this == LoginRequestResult.NotFound
fun LoginRequestResult.isFail() = this == LoginRequestResult.Fail
fun LoginRequestResult.isOffline() = this == LoginRequestResult.Offline
