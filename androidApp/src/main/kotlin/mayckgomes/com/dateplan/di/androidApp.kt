package mayckgomes.com.dateplan.di

import androidx.glance.appwidget.GlanceAppWidget
import mayckgomes.com.dateplan.BuildConfig
import mayckgomes.com.dateplan.core.utils.AppConfig
import mayckgomes.com.dateplan.core.utils.GetVersion
import mayckgomes.com.dateplan.core.utils.GetVersionAndroid
import mayckgomes.com.dateplan.domain.useCases.compromissos.ScheduleDatesAndroid
import mayckgomes.com.dateplan.domain.useCases.dates.ScheduleDatesInterface
import mayckgomes.com.dateplan.presentation.components.widget.RelationshipWidget
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val androidAppModules = module {

    single<ScheduleDatesInterface> { ScheduleDatesAndroid(get(), get(), androidContext()) }
    single<GetVersion> { GetVersionAndroid() }
    single<GlanceAppWidget>{ RelationshipWidget() }
    single {
        AppConfig(
            isDebug = BuildConfig.DEBUG,
            idWebClient = BuildConfig.GOOGLE_WEB_CLIENT_ID,
            apiBaseUrl = BuildConfig.API_BASE_URL,
        )
    }

}