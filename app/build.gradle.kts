plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)

    // apply google services plugin to the app module (project-level should expose the plugin)
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.healthmatedesign"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.healthmatedesign"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    // existing libs (using version catalog)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // -------- Firebase + Google Sign-In additions --------
    // BOM - controls versions for Firebase libs
    implementation(platform("com.google.firebase:firebase-bom:32.1.1"))

    // Firebase SDKs (KTX)
    implementation("com.google.firebase:firebase-auth-ktx")
    implementation("com.google.firebase:firebase-firestore-ktx")
    implementation("com.google.firebase:firebase-analytics-ktx")

    // Google Sign-In (Play services auth)
    implementation("com.google.android.gms:play-services-auth:20.7.0")
    // -----------------------------------------------------
}
