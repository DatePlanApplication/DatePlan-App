import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import java.util.Properties

plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    kotlin("plugin.serialization") version "2.1.20"
    id("com.google.gms.google-services")
    id("com.google.firebase.crashlytics")
    id("com.google.firebase.firebase-perf")
}

val localProperties = Properties().apply {
    val file = rootProject.file("local.properties")
    if (file.exists()) file.inputStream().use { load(it) }
}

// Lê um valor do local.properties (veja local.properties.example) ou usa o padrão.
fun localProp(name: String, default: String): String =
    localProperties.getProperty(name)?.takeIf { it.isNotBlank() } ?: default

// Valores de teste públicos do Google: seguros para desenvolvimento e forks.
val admobTestAppId = "ca-app-pub-3940256099942544~3347511713"
val admobTestBanner = "ca-app-pub-3940256099942544/6300978111"

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_11
    }
}
dependencies {
    implementation(projects.shared)

    implementation(libs.androidx.activity.compose)

    implementation(libs.compose.uiToolingPreview)
    implementation(libs.androidx.material3)
    debugImplementation(libs.compose.uiTooling)

    implementation(project.dependencies.platform("com.google.firebase:firebase-bom:34.2.0"))
    implementation(libs.firebase.messaging)
    implementation(libs.firebase.crashlytics)
    implementation(libs.firebase.perf)

    // ads

    implementation(libs.play.services.ads)

    //navgation
    implementation(libs.navigation.compose)

    // widget
    implementation(libs.androidx.glance.appwidget)
    implementation(libs.androidx.glance.material3)

    //gif
    implementation(libs.coil.compose)
    implementation(libs.coil.gif)

    //di
    implementation(project.dependencies.platform("io.insert-koin:koin-bom:4.2.0"))
    implementation(libs.koin.core)
    implementation(libs.koin.compose)
    implementation(libs.koin.android)

    // serialization

    implementation(libs.kotlinx.serialization.json)
    implementation(libs.kotlinx.datetime)

    implementation(libs.androidx.work.runtime.ktx)

    // calendar

    implementation(libs.kmp.date.time.picker)


}

android {
    namespace = "mayckgomes.com.dateplan"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "mayckgomes.com.dateplan"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 74
        versionName = "4.0.2"

        manifestPlaceholders["admobAppId"] = localProp("ADMOB_APP_ID", admobTestAppId)

        buildConfigField("String", "GOOGLE_WEB_CLIENT_ID", "\"${localProp("GOOGLE_WEB_CLIENT_ID", "")}\"")
        // 10.0.2.2 = localhost da máquina host, visto pelo emulador Android
        buildConfigField("String", "API_BASE_URL", "\"${localProp("API_BASE_URL", "http://10.0.2.2:8080")}\"")
        buildConfigField("String", "ADMOB_BANNER_DATE", "\"${localProp("ADMOB_BANNER_DATE", admobTestBanner)}\"")
        buildConfigField("String", "ADMOB_BANNER_MEMORIES", "\"${localProp("ADMOB_BANNER_MEMORIES", admobTestBanner)}\"")
        buildConfigField("String", "ADMOB_BANNER_PROFILE", "\"${localProp("ADMOB_BANNER_PROFILE", admobTestBanner)}\"")
        buildConfigField("String", "ADMOB_BANNER_RELATIONSHIP", "\"${localProp("ADMOB_BANNER_RELATIONSHIP", admobTestBanner)}\"")
        buildConfigField("String", "ADMOB_BANNER_HOME", "\"${localProp("ADMOB_BANNER_HOME", admobTestBanner)}\"")
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        debug {

            versionNameSuffix = "-debug"
        }
        release {

            isMinifyEnabled = true
            isShrinkResources = true

            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )

            // Para publicar de verdade, configure a sua própria signingConfig (não versionada).
            signingConfig = signingConfigs.getByName("debug")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
}