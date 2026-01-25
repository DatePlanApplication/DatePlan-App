package mayckgomes.com.dateplan.data.repository.sqldelight

import DatePlan.Database
import DatePlan.RelacionamentoQueries
import DatePlan.UserQueries
import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver

class DriverFactoryOffline(
    private val context: Context
) {

    fun createDriver(): SqlDriver {
        return AndroidSqliteDriver(
            Database.Schema,
            context.applicationContext,
            "dateplan.db"
        )
    }
}

fun createUserDatabaseOffline(driverFactory: DriverFactoryOffline): UserQueries {
    val driver = driverFactory.createDriver()
    val database = Database(driver)

    return database.userQueries
}

fun createRelationshipDatabaseOffline(driverFactory: DriverFactoryOffline): RelacionamentoQueries {
    val driver = driverFactory.createDriver()
    val database = Database(driver)

    return database.relacionamentoQueries
}


