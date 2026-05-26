package mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes

sealed class InvitesApiResults<out T> {
    data class Success<T>(val value: T) : mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults<T>()
    object Conflict : mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults<Nothing>()
    object NotFound : mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults<Nothing>()
    object Offline : mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesApiResults<Nothing>()
}