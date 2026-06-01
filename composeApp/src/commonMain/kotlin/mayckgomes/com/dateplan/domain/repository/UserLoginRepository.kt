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

    suspend fun setAccessToken(value: String) {

        accessToken.value = value

        repository.put("accessToken", value)

    }

    suspend fun setRefreshToken(value: String) {

        refreshToken.value = value

        repository.put("refreshToken", value)

    }

    fun getLoginData(): TokensResponse {

        return TokensResponse(
            accessToken = getAccessToken(),
            refreshToken = getRefreshToken()
        )

    }

    suspend fun saveLoginData(accessToken: String, refreshToken: String) {

        setAccessToken(accessToken)
        setRefreshToken(refreshToken)

    }

    fun clearLoginData() {

        repository.putDirect("accessToken", "")
        repository.putDirect("refreshToken", "")

        accessToken.value = ""
        refreshToken.value = ""

    }

}