import java.io.FileInputStream
import java.util.Properties

//val geminiApiKeyProvider = providers.gradleProperty("GEMINI_API_KEY")
//val geminiApiKey = geminiApiKeyProvider.orNull ?: ""

//val properties = Properties()
//properties.load(project.rootProject.file("local.properties").inputStream())

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.jetbrains.kotlin.android)
}
    android {
        namespace = "com.example.emojikey"
        compileSdk = 34

        defaultConfig {
            applicationId = "com.example.emojikey"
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

            buildFeatures {
                buildConfig = true
            }
        }

        compileOptions {
            sourceCompatibility = JavaVersion.VERSION_1_8
            targetCompatibility = JavaVersion.VERSION_1_8
        }
        kotlinOptions {
            jvmTarget = "1.8"
        }

        val apiKey = project.properties["GEMINI_API_KEY"] as? String ?: ""
        buildFeatures {
            viewBinding = true
        }

        if (apiKey.isNotEmpty()) {
            buildFeatures {
                buildConfig = true
            }

            defaultConfig {
           //     buildConfigField("String", "GEMINI_API_KEY", properties.getProperty("GEMINI_API_KEY", ""))
            }
        }
    }




dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.annotation)
    implementation(libs.androidx.lifecycle.livedata.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.kotlinx.coroutines.android)

    // Security & Biometrics
   // implementation(libs.androidx.biometric)
   // implementation(libs.androidx.security.crypto)
   // implementation(libs.google.ai.gemini.base)
    implementation(libs.generative.ai)

}


