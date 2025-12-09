plugins {
    kotlin("multiplatform")
    kotlin("plugin.serialization")
    id("com.android.library")
}

kotlin {
    androidTarget {
        compilations.all {
            kotlinOptions {
                jvmTarget = "1.8"
            }
        }
    }
    
    js(IR) {
        browser()
        binaries.executable()
    }
    
    sourceSets {
        val commonMain by getting {
            dependencies {
                // Kotlin Coroutines
                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
                
                // Kotlin Serialization
                implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.0")
                
                // DateTime
                implementation("org.jetbrains.kotlinx:kotlinx-datetime:0.4.1")
                
                // Koin for DI
                implementation("io.insert-koin:koin-core:3.5.0")
            }
        }
        
        val androidMain by getting {
            dependencies {
                // Firebase Android SDK
                implementation("com.google.firebase:firebase-auth-ktx:22.3.0")
                implementation("com.google.firebase:firebase-firestore-ktx:24.10.0")
                implementation("com.google.firebase:firebase-storage-ktx:20.3.0")
                implementation("com.google.firebase:firebase-messaging-ktx:23.4.0")
                implementation("com.google.firebase:firebase-database-ktx:20.3.0")
                
                // Android Coroutines
                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
                
                // AndroidX Lifecycle
                implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.6.2")
            }
        }
        
        val jsMain by getting {
            dependencies {
                // Firebase JS SDK (wrapper)
                implementation(npm("firebase", "10.7.1"))
            }
        }
    }
}

android {
    namespace = "com.chatapp.shared"
    compileSdk = 34
    
    defaultConfig {
        minSdk = 24
    }
    
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}
