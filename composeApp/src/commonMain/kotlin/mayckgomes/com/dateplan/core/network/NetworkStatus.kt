package mayckgomes.com.dateplan.core.network

enum class NetworkStatus {
    Online,Offline
}

fun NetworkStatus.isOnline() = this == NetworkStatus.Online
fun NetworkStatus.isOffline() = this == NetworkStatus.Offline