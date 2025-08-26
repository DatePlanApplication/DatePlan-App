package mayckgomes.com.dateplan.data.repository.sqldelight

import DatePlan.Database
import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

actual class DriverFactory actual constructor(): KoinComponent {

    val context: Context by inject()

    actual fun createDriver(): SqlDriver {
        return AndroidSqliteDriver(Database.Schema, context, "dateplan.db")
    }
}