plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.practica.analiticamovil"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.practica.analiticamovil"
        minSdk = 24
        targetSdk = 37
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
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)

// Retrofit: consumo de servicios REST
    implementation("com.squareup.retrofit2:retrofit:2.11.0")

// Gson: conversión de JSON a objetos Kotlin
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")

// Corrutinas vinculadas al ciclo de vida de Android
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
}