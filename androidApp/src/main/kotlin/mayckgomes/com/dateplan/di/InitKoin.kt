package mayckgomes.com.dateplan.di

import android.app.Application
import mayckgomes.com.dateplan.BuildConfig
import mayckgomes.com.dateplan.presentation.components.ads.AdsId
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext
import org.koin.core.context.GlobalContext.startKoin

class InitKoin : Application() {

    override fun onCreate() {
        super.onCreate()

        AdsId.configure(
            date = BuildConfig.ADMOB_BANNER_DATE,
            memories = BuildConfig.ADMOB_BANNER_MEMORIES,
            profile = BuildConfig.ADMOB_BANNER_PROFILE,
            relationship = BuildConfig.ADMOB_BANNER_RELATIONSHIP,
            home = BuildConfig.ADMOB_BANNER_HOME,
        )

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