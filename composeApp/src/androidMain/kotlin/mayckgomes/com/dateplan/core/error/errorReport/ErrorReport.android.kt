package mayckgomes.com.dateplan.core.error.errorReport

import com.google.firebase.crashlytics.FirebaseCrashlytics
import mayckgomes.com.dateplan.core.error.custom.NonException

actual class ErrorReport {
    actual fun report(error: Exception) {

        FirebaseCrashlytics.getInstance()
            .recordException(error)

    }

    actual fun report(error: String) {

        FirebaseCrashlytics.getInstance()
            .recordException(NonException(error))

    }
}