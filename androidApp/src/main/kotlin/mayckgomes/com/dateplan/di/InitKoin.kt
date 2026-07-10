package mayckgomes.com.dateplan.di

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext
import org.koin.core.context.GlobalContext.startKoin

class InitKoin : Application() {

    override fun onCreate() {
        super.onCreate()

        if (GlobalContext.getOrNull() == null) {
            startKoin {
                androidContext(this@InitKoin)
                modules(
                    platafromModules,
                    commonModules,
                    androidAppModules
                )
            }
        }

    }

}