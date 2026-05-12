plugins {
    id("com.android.application")
    id("kotlin-android")
    id("dev.flutter.flutter-gradle-plugin")
    // Плагин Google Services теперь подтянется из корневого конфига
    id("com.google.gms.google-services") 
}

android {
    namespace = "com.darseslatgich"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        isCoreLibraryDesugaringEnabled = true
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    defaultConfig {
        applicationId = "com.darseslatgich"
        // Для Firebase и уведомлений лучше зафиксировать 21 или выше
        minSdk = flutter.minSdkVersion 
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
        
        multiDexEnabled = true
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

flutter {
    source = "../.."
}

dependencies {
    // Поддержка новых функций Java на старых Android (нужно для уведомлений)
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.0.3")
}
