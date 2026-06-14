package mayckgomes.com.dateplan.domain.useCases.screens

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.presentation.screens.main.home.HomeViewmodel
import mayckgomes.com.dateplan.presentation.screens.main.relationship.RelationshipViewmodel

class SyncScreens(
    private val homeViewmodel: HomeViewmodel,
    private val relationshipViewmodel: RelationshipViewmodel
) {


    fun loadScreens() {

        homeViewmodel.getDates()
        relationshipViewmodel.getPartnerName()
        relationshipViewmodel.getMemories()

    }


    private fun updateHome() {

        homeViewmodel.getDates()

    }

    private fun updateRelationship() {

        relationshipViewmodel.getPartnerName()
        relationshipViewmodel.getMemories()

    }

    fun updateAll() {

        CoroutineScope(Dispatchers.IO).launch {
            launch { updateRelationship() }
            launch { updateHome() }
        }

    }


}