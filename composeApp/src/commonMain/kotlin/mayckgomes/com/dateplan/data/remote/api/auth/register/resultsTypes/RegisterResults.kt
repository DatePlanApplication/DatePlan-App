package mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes

sealed class RegisterResults<out T> {
    data class Sucess<T>(val data: T) : mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterResults<T>()
    object Conflit : mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterResults<Nothing>()
    object Offline: mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterResults<Nothing>()
}