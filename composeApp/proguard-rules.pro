-dontwarn java.lang.management.ManagementFactory
-dontwarn java.lang.management.RuntimeMXBean
# Preserve classes do Ktor, Kotlinx Serialization etc., se você usa
-keep class io.ktor.** { *; }
-keep class kotlinx.serialization.** { *; }

# Se usa coroutines
-keepclassmembers class kotlinx.coroutines.** {
    *;
}
-keepclassmembers class kotlin.coroutines.** {
    *;
}
-keep class kotlin.coroutines.** { *; }

# Para evitar remoção de anotações do Koin
-keepattributes *Annotation*
-keep class org.koin.** { *; }

# Para manter ViewModels e classes usadas via reflection
-keepclassmembers class * {
    @androidx.lifecycle.ViewModel *;
}

-keep class mayckgomes.com.dateplan.shared.** { *; }