plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.google.services) apply false
}

val analyticsEnabled = file("google-services.json").isFile
if (analyticsEnabled) apply(plugin = "com.google.gms.google-services")

android {
    namespace = "com.yesh.database"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.yesh.database"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    if (analyticsEnabled) {
        implementation(platform(libs.firebase.bom))
        implementation(libs.firebase.analytics)
    }
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}
