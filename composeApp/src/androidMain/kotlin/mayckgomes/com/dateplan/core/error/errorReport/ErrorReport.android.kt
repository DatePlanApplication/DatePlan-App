package mayckgomes.com.dateplan.core.error.errorReport

import com.google.firebase.crashlytics.FirebaseCrashlytics

actual class ErrorReport {
    actual fun report(error: Exception) {

        FirebaseCrashlytics.getInstance()
            .recordException(error)

    }
}