plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.commit451.notifire.sample"
    compileSdk {
        version = release(libs.versions.compileSdk.get().toInt()) {
            minorApiLevel = libs.versions.compileSdkMinor.get().toInt()
        }
    }

    defaultConfig {
        applicationId = "com.commit451.notifire.sample"
        // appcompat 1.8 requires API 23; the library still supports API 24.
        minSdk = libs.versions.minSdk.get().toInt()
        targetSdk = libs.versions.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(libs.versions.compilerJdk.get().toInt())
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.firebase.messaging)
    implementation(project(":notifire"))
}
