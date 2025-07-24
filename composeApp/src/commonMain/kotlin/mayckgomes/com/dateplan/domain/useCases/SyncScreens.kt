package mayckgomes.com.dateplan.domain.useCases

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.presentation.home.HomeViewmodel
import mayckgomes.com.dateplan.presentation.profile.ProfileViewmodel

class SyncScreens(
    private val homeViewmodel: HomeViewmodel,
    private val profileViewmodel: ProfileViewmodel
) {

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


    private val _updateAll = MutableStateFlow(false)
    val updateAll = _updateAll.asStateFlow()

    fun updateAllTrue(){
        _updateAll.value = true
    }

    fun updateAllFalse(){
        _updateAll.value = false
    }


}