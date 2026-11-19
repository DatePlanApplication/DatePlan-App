package mayckgomes.com.dateplan.di

import mayckgomes.com.dateplan.domain.useCases.dates.ScheduleDatesInterface
import mayckgomes.com.dateplan.domain.useCases.dates.ScheduleDatesIOS
import org.koin.core.context.startKoin
import org.koin.dsl.module

/** Equivalente iOS do `androidAppModules` (o que no Android vive no módulo androidApp). */
val iosAppModules = module {
    single<ScheduleDatesInterface> { ScheduleDatesIOS() }
}

/** Chamado por MainViewController. Seguro chamar mais de uma vez. */
fun initKoin() {
    startKoin {
        modules(
            platafromModules,
            commonModules,
            iosAppModules
        )
    }
}
