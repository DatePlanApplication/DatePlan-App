import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    kotlin("plugin.serialization") version "2.1.20"
    id("app.cash.sqldelight") version "2.3.2"
}

kotlin {
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "Shared"
            isStatic = true
            linkerOpts.add("-lsqlite3")
        }
    }
    
    androidLibrary {
        namespace = "mayckgomes.com.dateplan.shared"
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()

        compilerOptions {
            jvmTarget = JvmTarget.JVM_11
        }
        withHostTest {
            isIncludeAndroidResources = true
        }
    }
    
    sourceSets {
        androidMain.dependencies {
            implementation(libs.compose.uiToolingPreview)

            // ads

            implementation(libs.play.services.ads)

            // firebase

            implementation(project.dependencies.platform("com.google.firebase:firebase-bom:34.2.0"))
            implementation(libs.firebase.messaging)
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

            //di
            implementation(libs.koin.android)

            // engine HTTP (no iOS é o Darwin)
            implementation(libs.ktor.client.cio)
        }
        commonMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)

            // navgation

            implementation(libs.navigation.compose)

            // di

            implementation(project.dependencies.platform("io.insert-koin:koin-bom:4.2.0"))
            implementation(libs.koin.core)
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
            implementation(libs.ktor.client.darwin)

            // database

            implementation(libs.native.driver)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }

    androidLibrary {
        experimentalProperties["android.experimental.kmp.enableAndroidResources"] = true
    }

}

dependencies {
    androidRuntimeClasspath(libs.compose.uiTooling)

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

