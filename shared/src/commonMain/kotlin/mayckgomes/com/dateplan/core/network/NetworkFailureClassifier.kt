package mayckgomes.com.dateplan.core.network

import kotlinx.io.IOException

/**
 * Decide o [NetworkStatus] apenas pelo resultado das requisições (sem checar a conectividade do aparelho).
 *
 * - O servidor respondeu (2xx, 4xx, 500...)  -> [NetworkStatus.Online]
 * - 502 / 503 / 504                          -> [NetworkStatus.Maintenance] (servidor fora do ar)
 * - Falha ao chegar no servidor:
 *     - DNS não resolve / rede inacessível    -> [NetworkStatus.Offline] (aparelho sem internet)
 *     - recusou conexão / timeout / reset     -> [NetworkStatus.Maintenance] (servidor inalcançável)
 *
 * Limitação: sem checar o aparelho, a distinção em falhas de conexão é heurística (tipo e mensagem da exceção).
 * Um timeout com sinal muito fraco é tratado como servidor indisponível.
 */
object NetworkFailureClassifier {

    private val serverDownCodes = setOf(502, 503, 504)

    private val offlineTypeMarkers = listOf("unknownhost", "unresolvedaddress", "noroutetohost")

    private val offlineMessageMarkers = listOf(
        "unable to resolve host",
        "no address associated",
        "nodename nor servname",
        "network is unreachable",
        "not connected to the internet",
        "no internet",
        // Darwin (iOS / NSURLError -1009 e -1003)
        "connection appears to be offline",
        "hostname could not be found"
    )

    fun isServerDown(statusCode: Int): Boolean = statusCode in serverDownCodes

    /**
     * @return [NetworkStatus.Offline] ou [NetworkStatus.Maintenance] se [error] for uma falha de conexão;
     * `null` se a exceção não tem relação com a rede (o chamador não deve alterar o status).
     */
    fun fromException(error: Throwable): NetworkStatus? {

        val chain = generateSequence(error) { it.cause }.take(8).toList()

        val looksOffline = chain.any { throwable ->

            val type = throwable::class.simpleName.orEmpty().lowercase()
            val message = throwable.message.orEmpty().lowercase()

            offlineTypeMarkers.any { type.contains(it) } ||
                    offlineMessageMarkers.any { message.contains(it) }
        }

        if (looksOffline) return NetworkStatus.Offline

        val isConnectionFailure = chain.any { throwable ->

            val type = throwable::class.simpleName.orEmpty().lowercase()

            throwable is IOException || type.contains("timeout") || type.contains("connect")
        }

        return if (isConnectionFailure) NetworkStatus.Maintenance else null
    }

}
