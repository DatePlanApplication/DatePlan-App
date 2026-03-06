import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    kotlin("plugin.serialization") version "2.1.20"
    id("app.cash.sqldelight") version "2.2.1"
    id("com.google.gms.google-services")
}

kotlin {
    androidTarget {
        @OptIn(ExperimentalKotlinGradlePluginApi::class)
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }
    
    listOf(
        iosX64(),
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true
        }
    }
    
    sourceSets {
        
        androidMain.dependencies {

            // cmp

            implementation(compose.preview)
            implementation(libs.androidx.activity.compose)

            // ads

            implementation(libs.play.services.ads)

            // firebase

            implementation(project.dependencies.platform("com.google.firebase:firebase-bom:34.2.0"))
            implementation(libs.google.firebase.messaging)
            implementation ("com.google.firebase:firebase-crashlytics")
            implementation ("com.google.firebase:firebase-analytics")

            // database

            implementation(libs.android.driver)

            // CoroutineWorker
            implementation("androidx.work:work-runtime-ktx:2.11.0")

            // glance
            implementation("androidx.glance:glance-appwidget:1.1.1")
            // For interop APIs with Material 3
            implementation("androidx.glance:glance-material3:1.1.1")

            //gif
            implementation("io.coil-kt:coil-compose:2.6.0")
            implementation("io.coil-kt:coil-gif:2.6.0")

        }
        commonMain.dependencies {

            // cmp

            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodel)
            implementation(libs.androidx.lifecycle.runtimeCompose)

            // navgation

            implementation(libs.navigation.compose)

            // viewmodel

            implementation(libs.lifecycle.viewmodel.compose)

            // di

            implementation(libs.koin.compose)
            implementation(libs.koin.compose.viewmodel)
            implementation(libs.koin.compose.viewmodel.navigation)

            // serialization

            implementation(libs.kotlinx.serialization.json)

            // database

            implementation(libs.multiplatform.settings.no.arg)
            implementation(libs.multiplatform.settings)

            // commonMain or Android-only build.gradle(.kts)
            implementation(libs.ksafe)
            implementation(libs.ksafe.compose) // ← Compose state (optional)

            // api client

            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.cio)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.ktor.client.logging)

            // calendar

            implementation(libs.kmp.date.time.picker)
        }
        iosMain.dependencies {

            // database

            implementation(libs.native.driver)
        }
    }
}

android {
    namespace = "mayckgomes.com.dateplan"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "mayckgomes.com.dateplan"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 63
        versionName = "3.0.1-beta"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("debug")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.15"
    }

}

sqldelight {
    databases {
        create("Database"){ // database name

            version = 6

            packageName.set("DatePlan") // lugar onde sera guardado
            schemaOutputDirectory.set(file("src/commonMain/sqldelight/DatePlan"))
            migrationOutputDirectory.set(file("src/commonMain/sqldelight/migrations"))
        }
    }
}

dependencies {

    debugImplementation(compose.uiTooling)
}

