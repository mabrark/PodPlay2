plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.jetbrains.kotlin.android)
}

android {
    namespace = "com.raywenderlich.podplay"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.raywenderlich.podplay"
        minSdk = 24
        targetSdk = 34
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

    buildFeatures {
        viewBinding = true
        buildConfig = true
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
//    // Android Core Libraries:
//    implementation(libs.androidx.core.ktx)
//    implementation(libs.androidx.appcompat)
//    implementation(libs.material)
//    implementation(libs.androidx.activity)
//    implementation(libs.androidx.constraintlayout)
//
//    //New Additions:
//    // Fragment-Ktx:
//    implementation("androidx.fragment:fragment-ktx:1.8.1")
//
//    // Activity:
//    implementation("androidx.activity:activity-ktx:1.12.2")
//
//    // View Model:
//    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.10.0")
//
//    // Recyclerview:
//    implementation("androidx.recyclerview:recyclerview:1.4.0")
//
//    // Networking: Retrofit + Gson
//    implementation("com.squareup.retrofit2:retrofit:2.9.0")
//    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
//
//    // Kotlin Coroutines
//    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
//    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
//
//    // Images Loading (Glide):
//    implementation("com.github.bumptech.glide:glide:4.16.0")
//
//    // Unit Testing:
//    testImplementation(libs.junit)
//
//    // Android Instrumented Tests:
//    androidTestImplementation(libs.androidx.junit)
//    androidTestImplementation(libs.androidx.espresso.core)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)

    implementation(libs.retrofit)
    implementation(libs.converter)
    implementation(libs.androidx.recyclerview)
    implementation(libs.glide)

    implementation(libs.androidx.fragment)
    implementation(libs.fragment.ktx)

    implementation(libs.okhttp)
    implementation(libs.logging.interceptor)
    implementation(libs.media)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}