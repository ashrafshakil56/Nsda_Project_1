plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.restapi"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.restapi"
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
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

   //retrofit
    // Retrofit core library
    implementation("com.squareup.retrofit2:retrofit:3.0.0")
// Converter library for JSON (e.g., Gson)
    implementation("com.squareup.retrofit2:converter-gson:3.0.0")
// Optional: OkHttp logging interceptor for network request logging
    implementation("com.squareup.okhttp3:logging-interceptor:4.9.0")

    //ViewModel and LiveData
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.9,4")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.9.4")

    //Image Loader
    implementation("com.github.bumptech.glide:glide:5.0.5")

}