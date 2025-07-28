package mayckgomes.com.dateplan.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.relacionamento.ApiRelacionamento
import mayckgomes.com.dateplan.user.UserClass

class ProfileViewmodel(
    private val userClass: UserClass,
    private val api: ApiRelacionamento
): ViewModel() {

    val user = userClass.actualUser



    private val _loadingIndicator = MutableStateFlow(false)
    val loadingIndicator = _loadingIndicator.asStateFlow()

    suspend fun loadingIndicatorTrue(){
        _loadingIndicator.value = true

        delay(100)

        _loadingIndicator.value = false

    }



    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun isLoadingTrue(){
        _isLoading.value = true
    }

    fun isLoadingFalse(){
        _isLoading.value = false
    }



    private val _nomeRelacionamento = MutableStateFlow("")
    val nomeRelacionamento = _nomeRelacionamento.asStateFlow()

    fun nomeRelacionamentoUpdate(text: String){
        _nomeRelacionamento.value = text
    }

    fun getRelacionamentoName(){

        viewModelScope.launch {

            if (user.value.idRelacionamento != null){

                loadingIndicatorTrue()

                isLoadingTrue()

                val relacionamento =
                    api.getRelacionamento(user.value.idRelacionamento!!, user.value.token!!)

                when {

                    relacionamento.idUser1 == user.value.publicId -> nomeRelacionamentoUpdate(
                        relacionamento.nomeUser2
                    )

                    else -> nomeRelacionamentoUpdate(relacionamento.nomeUser1)
                }

                isLoadingFalse()
            }

        }

    }

    suspend fun logout(){

        userClass.logoutUser()

    }

    init {

        getRelacionamentoName()
    }

}