package mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes

sealed class InvitesResults<out T> {
    data class Success<T>(val data: T) : mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults<T>()
    object Conflict : mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults<Nothing>()
    object NotFound : mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults<Nothing>()
    object Offline : mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes.InvitesResults<Nothing>()
}