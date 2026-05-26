package mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes

sealed class RegisterApiResults<out T> {
    data class Sucess<T>(val data: T) : mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterApiResults<T>()
    object Conflit : mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterApiResults<Nothing>()
    object Offline: mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterApiResults<Nothing>()
}