plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.androidBuiltInKotlin)
    id("com.google.gms.google-services")
    id("com.google.firebase.crashlytics")
    id("com.google.firebase.firebase-perf")
}

dependencies{

    // cmp

    //implementation(libs.ui.tooling.preview)
    implementation(libs.androidx.activity.compose)

    // ads

    implementation(libs.play.services.ads)

    // firebase

    implementation(project.dependencies.platform("com.google.firebase:firebase-bom:34.2.0"))
    implementation(libs.google.firebase.messaging)
    implementation(libs.firebase.crashlytics)
    implementation(libs.firebase.perf)

    implementation(libs.androidx.credentials)
    implementation(libs.google.firebase.auth.ktx)
    implementation(libs.androidx.credentials.play.services.auth)
    implementation(libs.googleid)
    implementation(libs.kotlinx.coroutines.play.services)

    // database

    implementation(libs.android.driver)

    // CoroutineWorker
    implementation(libs.androidx.work.runtime.ktx)

    // glance
    implementation(libs.androidx.glance.appwidget)
    implementation(libs.androidx.glance.material3)

    //gif
    implementation(libs.coil.compose)
    implementation(libs.coil.gif)

    implementation(projects.composeApp)

}

android {
    namespace = "mayckgomes.com.dateplan"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "mayckgomes.com.dateplan"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 72

        versionName = "4.0.0"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        debug {

            resValue("string", "app_name", "DatePlan Debug")
            versionNameSuffix = "-debug"

            //buildConfigField("String", "GOOGLE_WEB_CLIENT_ID", "\"${localProperties["GOOGLE_WEB_CLIENT_ID"]}\"")

        }
        release {

            isMinifyEnabled = true
            isShrinkResources = true

            versionNameSuffix = "-prod"

            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )

            resValue("string", "app_name", "DatePlan")

            signingConfig = signingConfigs.getByName("debug")

            //buildConfigField("String", "GOOGLE_WEB_CLIENT_ID", "\"${localProperties["GOOGLE_WEB_CLIENT_ID"]}\"")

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

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.15"
    }

}