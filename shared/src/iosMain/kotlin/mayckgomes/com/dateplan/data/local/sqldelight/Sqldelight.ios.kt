package mayckgomes.com.dateplan.data.local.sqldelight

import DatePlan.Database
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver

actual class DriverFactory actual constructor() {
    actual fun createDriver(): SqlDriver {
        // Mesmo nome do Android ("test.db" era um resto de template).
        return NativeSqliteDriver(Database.Schema, "dateplan.db")
    }
}
