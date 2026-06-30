package mayckgomes.com.dateplan.core.network

enum class NetworkStatus {
    Online,Offline,Maintenance
}

fun NetworkStatus.isOnline() = this == NetworkStatus.Online
fun NetworkStatus.isOffline() = this == NetworkStatus.Offline
fun NetworkStatus.isMaintenance() = this == NetworkStatus.Maintenance