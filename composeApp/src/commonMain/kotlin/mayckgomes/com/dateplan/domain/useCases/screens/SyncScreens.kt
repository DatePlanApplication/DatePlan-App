package mayckgomes.com.dateplan.domain.useCases.screens

import mayckgomes.com.dateplan.presentation.home.HomeViewmodel
import mayckgomes.com.dateplan.presentation.relationship.RelationshipViewmodel

class SyncScreens(
    private val homeViewmodel: HomeViewmodel,
    private val relationshipViewmodel: RelationshipViewmodel
) {


    fun loadScreens(){

        homeViewmodel.getCompromissos()
        relationshipViewmodel.getPartnerName()

    }


    fun updateHome(){

        homeViewmodel.updateCompromissos()

    }

    fun updateProfile(){

        relationshipViewmodel.updatePartnerName()

    }

    fun updateAll(){

        updateHome()
        updateProfile()

    }


}