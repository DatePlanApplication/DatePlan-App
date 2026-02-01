package mayckgomes.com.dateplan.domain.useCases.screens

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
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
        relationshipViewmodel.updateMemories()

    }

    fun updateAll(){

        CoroutineScope(Dispatchers.IO).launch{
            launch{ updateProfile() }
            launch{ updateHome() }
        }

    }


}