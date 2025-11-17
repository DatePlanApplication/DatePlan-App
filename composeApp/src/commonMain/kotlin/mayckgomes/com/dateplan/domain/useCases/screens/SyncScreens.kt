package mayckgomes.com.dateplan.domain.useCases.screens

import mayckgomes.com.dateplan.presentation.home.HomeViewmodel
import mayckgomes.com.dateplan.presentation.profile.ProfileViewmodel

class SyncScreens(
    private val homeViewmodel: HomeViewmodel,
    private val profileViewmodel: ProfileViewmodel
) {


    fun loadScreens(){

        homeViewmodel.getCompromissos()
        profileViewmodel.getRelacionamentoName()

    }


    fun updateHome(){

        homeViewmodel.updateCompromissos()

    }

    fun updateProfile(){

        profileViewmodel.updateRelacionamentoName()

    }

    fun updateAll(){

        updateHome()
        updateProfile()

    }


}