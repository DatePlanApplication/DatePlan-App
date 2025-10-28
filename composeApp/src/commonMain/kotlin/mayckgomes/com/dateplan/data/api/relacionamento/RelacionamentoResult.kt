package mayckgomes.com.dateplan.data.api.relacionamento

enum class RelacionamentoResult {
    None, Sucess, Fail, Offline
}

fun RelacionamentoResult.isSucess() = this == RelacionamentoResult.Sucess
fun RelacionamentoResult.isOffline() = this == RelacionamentoResult.Offline
fun RelacionamentoResult.isFail() = this == RelacionamentoResult.Fail
fun RelacionamentoResult.isNone() = this == RelacionamentoResult.None