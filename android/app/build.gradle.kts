plugins { id("com.android.application") }
android {
    namespace = "app.okur.android"
    compileSdk = 34
    defaultConfig {
        applicationId = "app.okur.android"
        minSdk = 26
        targetSdk = 34
        versionCode = (System.getenv("GITHUB_RUN_NUMBER") ?: "1").toInt()
        versionName = "1." + (System.getenv("GITHUB_RUN_NUMBER") ?: "0")
        ndk { abiFilters += "arm64-v8a" }
    }
    signingConfigs {
        create("okur") {
            storeFile = file("../okur.jks"); storePassword = "okurokur"; keyAlias = "okur"; keyPassword = "okurokur"
        }
    }
    buildTypes {
        getByName("release") { isMinifyEnabled = false; signingConfig = signingConfigs.getByName("okur") }
    }
    packaging { jniLibs { useLegacyPackaging = true } } // motor kitaplığı APK'da sıkışık: indirme küçük
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
}

dependencies {
    // film sesleri (Supertonic 3) — Stüdyo ile aynı sürüm
    implementation("com.microsoft.onnxruntime:onnxruntime-android:1.24.3")
    testImplementation("com.microsoft.onnxruntime:onnxruntime:1.24.3")
    testImplementation("junit:junit:4.13.2")
}
