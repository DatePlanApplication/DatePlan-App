package mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes

sealed class InvitesApiResults<out T> {
    data class Success<T>(val value: T) : InvitesApiResults<T>()
    object Conflict : InvitesApiResults<Nothing>()
    object NotFound : InvitesApiResults<Nothing>()
    object Offline : InvitesApiResults<Nothing>()
}