package mayckgomes.com.dateplan.presentation.screens.main.profile.aboutApp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mayckgomes.com.dateplan.core.utils.GetVersion

class AboutAppViewmodel(
    private val getVersion: GetVersion,

): ViewModel() {

    fun getVersion() = getVersion.getVersion()

    fun getBuildCode() = getVersion.getBuildCode()

    private val _goToBugReport = MutableStateFlow(false)
    val goToBugReport = _goToBugReport.asStateFlow()

    fun setgoToBugReport(value: Boolean){

        _goToBugReport.value = value

    }

    private val _goToGitHub = MutableStateFlow(false)
    val goToGitHub = _goToGitHub.asStateFlow()

    fun setgoToGitHub(value: Boolean){

        _goToGitHub.value = value

    }

    private val _goFeedbackForm = MutableStateFlow(false)
    val goFeedbackForm = _goFeedbackForm.asStateFlow()

    fun setgoFeedbackForm(value: Boolean){

        _goFeedbackForm.value = value

    }

}