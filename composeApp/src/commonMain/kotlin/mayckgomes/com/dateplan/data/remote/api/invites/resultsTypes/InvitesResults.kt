package mayckgomes.com.dateplan.data.remote.api.invites.resultsTypes

sealed class InvitesResults<out T> {
    data class Success<T>(val data: T) : InvitesResults<T>()
    object Conflict : InvitesResults<Nothing>()
    object NotFound : InvitesResults<Nothing>()
    object Offline : InvitesResults<Nothing>()
    object Error : InvitesResults<Nothing>()
}