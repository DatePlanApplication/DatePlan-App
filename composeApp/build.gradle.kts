import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import java.util.Properties

val localProperties = Properties().apply {
    val file = rootProject.file("local.properties")
    if (file.exists()) load(file.inputStream())
}

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    kotlin("plugin.serialization") version "2.1.20"
    id("app.cash.sqldelight") version "2.3.2"
    id("com.google.gms.google-services")
    id("com.google.firebase.crashlytics")
    id("com.google.firebase.firebase-perf")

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

        }
        commonMain.dependencies {

            // cmp

            implementation(libs.runtime)
            implementation(libs.foundation)
            implementation(libs.material3)
            implementation(libs.ui)
            implementation(libs.components.resources)
            //implementation(libs.ui.tooling.preview)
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


            implementation(libs.ksafe)
            implementation(libs.ksafe.compose)

            // api client

            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.cio)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.ktor.client.logging)
            implementation(libs.ktor.client.auth)

            // calendar

            implementation(libs.kmp.date.time.picker)

            // jwt

            implementation(libs.jwt.kt)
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

            buildConfigField("String", "GOOGLE_WEB_CLIENT_ID", "\"${localProperties["GOOGLE_WEB_CLIENT_ID"]}\"")

        }
        release {

            isMinifyEnabled = true
            isShrinkResources = true

            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )

            resValue("string", "app_name", "DatePlan")

            signingConfig = signingConfigs.getByName("debug")

            buildConfigField("String", "GOOGLE_WEB_CLIENT_ID", "\"${localProperties["GOOGLE_WEB_CLIENT_ID"]}\"")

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

sqldelight {
    databases {
        create("Database") { // database name

            version = 7

            packageName.set("DatePlan") // lugar onde sera guardado
            schemaOutputDirectory.set(file("src/commonMain/sqldelight/DatePlan"))
            migrationOutputDirectory.set(file("src/commonMain/sqldelight/migrations"))
        }
    }
}

dependencies {

    debugImplementation(compose.uiTooling)
}

buildscript{

    dependencies{



    }

}

