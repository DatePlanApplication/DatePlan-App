package mayckgomes.com.dateplan.domain.useCases.screens

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class SyncScreens {


    private val _updateHome = MutableStateFlow(false)
    val updateHome = _updateHome.asStateFlow()

    fun updateHomeTrue(){
        _updateHome.value = true
    }

    fun updateHomeFalse(){
        _updateHome.value = false
    }



    private val _updateProfile = MutableStateFlow(false)
    val updateProfile = _updateProfile.asStateFlow()

    fun updateProfileTrue(){
        _updateProfile.value = true
    }

    fun updateProfileFalse() {
        _updateProfile.value = false
    }


    fun updateAllTrue(){
        _updateProfile.value = true
        _updateHome.value = true
    }


}