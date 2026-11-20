package mayckgomes.com.dateplan.core.utils

import androidx.compose.runtime.Composable

object Redirect {

    @Composable
    fun PolicyPrivacy(){
        OpenUrl("https://dateplanapp.netlify.app/policy-privacy")
    }

    @Composable
    fun TermsOfUse(){
        OpenUrl("https://dateplanapp.netlify.app/terms-of-use")
    }

    @Composable
    fun BugReport(){
        OpenUrl("https://dateplanapp.netlify.app/bug-report-form")
    }

    @Composable
    fun GitHub(){
        OpenUrl("https://github.com/DatePlanApplication")
    }

    @Composable
    fun Feedback(){
        OpenUrl("https://dateplanapp.netlify.app/feedback-form")
    }

}