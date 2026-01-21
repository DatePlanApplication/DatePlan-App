package mayckgomes.com.dateplan.domain.models.user

sealed class UserSession {
    object Unauthenticated : UserSession()
    data class Authenticated(val user: User) : UserSession()
    data class AuthenticatedOffline(val user: User) : UserSession()
}