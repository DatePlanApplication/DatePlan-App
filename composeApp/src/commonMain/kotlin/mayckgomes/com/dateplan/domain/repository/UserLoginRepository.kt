package mayckgomes.com.dateplan.domain.repository

import eu.anifantakis.lib.ksafe.KSafe
import kotlinx.coroutines.flow.MutableStateFlow
import mayckgomes.com.dateplan.domain.models.tokens.TokensResponse

class UserLoginRepository(
    val repository: KSafe
) {

    private val accessTokenByRepository = repository.getDirect("accessToken", "")
    private val refreshTokenByRepository = repository.getDirect("refreshToken", "")

    private val accessToken = MutableStateFlow(accessTokenByRepository)
    private val refreshToken = MutableStateFlow(refreshTokenByRepository)

    fun getAccessToken() = accessToken.value

    fun getRefreshToken() = refreshToken.value

    fun setAccessToken(value: String) {

        accessToken.value = value

        repository.putDirect("accessToken", value)

    }

    fun setRefreshToken(value: String) {

        refreshToken.value = value

        repository.putDirect("refreshToken", value)

    }

    fun getLoginData(): TokensResponse {

        return TokensResponse(
            accessToken = getAccessToken(),
            refreshToken = getRefreshToken()
        )

    }

    fun saveLoginData(accessToken: String, refreshToken: String) {

        println("SALVANDO ACCESS -> ${accessToken.take(40)}")
        println("SALVANDO REFRESH -> ${refreshToken.take(40)}")

        setAccessToken(accessToken)
        setRefreshToken(refreshToken)

    }

    fun clearLoginData() {

        accessToken.value = ""
        refreshToken.value = ""

        repository.putDirect("accessToken", "")
        repository.putDirect("refreshToken", "")

        println("ACCESS APÓS LIMPAR -> ${getAccessToken()}")
        println("REFRESH APÓS LIMPAR -> ${getRefreshToken()}")

    }

}