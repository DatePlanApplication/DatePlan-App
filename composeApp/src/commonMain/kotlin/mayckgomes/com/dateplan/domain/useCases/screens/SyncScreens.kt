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
        relationshipViewmodel.getMemories()

    }


    fun updateHome(){

        homeViewmodel.updateCompromissos()

    }

    fun updateProfile(){

        relationshipViewmodel.updatePartnerName()
        relationshipViewmodel.getMemories()

    }

    fun updateAll(){

        homeViewmodel.updateCompromissos()
        relationshipViewmodel.updatePartnerName()
        relationshipViewmodel.getMemories()

    }


}