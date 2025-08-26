package mayckgomes.com.dateplan.domain.models.compromisso

enum class CompromissoResult {
    None,Fail,Sucess,NotFound,Conflict,Offline
}

fun CompromissoResult.isNone() = this == CompromissoResult.None
fun CompromissoResult.isFail() = this == CompromissoResult.Fail
fun CompromissoResult.isSucess() = this == CompromissoResult.Sucess
fun CompromissoResult.isNotFound() = this == CompromissoResult.NotFound
fun CompromissoResult.isConflit() = this == CompromissoResult.Conflict
fun CompromissoResult.isOffline() = this == CompromissoResult.Offline