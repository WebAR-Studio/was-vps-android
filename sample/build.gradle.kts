plugins {
    id("com.android.application")
    id("kotlin-android")
    id("kotlin-kapt")
    id("kotlin-parcelize")
}

android {

    namespace = "com.arstudio.wasvps_android_prototype"

    compileSdk = 36
    defaultConfig {
        applicationId = "com.arstudio.wasvps_android_prototype"
        minSdk = Version.minSdk
        targetSdk = Version.targetSdk
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_1_8.toString()
    }
    buildFeatures {
        viewBinding = true
        buildConfig = true
    }
}

dependencies {
    implementation(project(":wasvps-sdk"))

    implementation(Lib.coreKtx)
    implementation(Lib.appcompat)
    implementation(Lib.material)

    implementation(Lib.viewBindingPropertyDelegate)

    implementation(Lib.lifecycleRuntimeKtx)
    implementation(Lib.lifecycleViewmodelKtx)
    implementation(Lib.lifecycleExtensions)

    implementation(Lib.osmdroid)
}