    plugins {
        alias(libs.plugins.android.application)
        alias(libs.plugins.kotlin.android)
        id("com.google.dagger.hilt.android")//Применяем плагин хилт
        id("com.google.devtools.ksp") // Применяем плагин KSP
    }

    android {
        namespace = "com.example.loveapi"
        compileSdk = 35

        defaultConfig {
            applicationId = "com.example.loveapi"
            minSdk = 27
            targetSdk = 35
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
        buildFeatures{
            viewBinding = true
        }
    }

    dependencies {

        implementation(libs.androidx.core.ktx)
        implementation(libs.androidx.appcompat)
        implementation(libs.material)
        implementation(libs.androidx.activity)
        implementation(libs.androidx.constraintlayout)
        implementation(libs.androidx.recyclerview)
        implementation(libs.androidx.recyclerview)
        testImplementation(libs.junit)
        androidTestImplementation(libs.androidx.junit)
        androidTestImplementation(libs.androidx.espresso.core)

        //network
        implementation("com.squareup.retrofit2:retrofit:3.0.0")
        implementation("com.squareup.retrofit2:converter-gson:3.0.0")
        //navigation
        val nav_version = "2.9.0"
        implementation("androidx.navigation:navigation-fragment:$nav_version")
        implementation("androidx.navigation:navigation-ui:$nav_version")
    //    //hilt
        implementation("com.google.dagger:hilt-android:2.56.2")
        ksp("com.google.dagger:hilt-android-compiler:2.56.2")
        //page indicator
        implementation("com.tbuonomo:dotsindicator:5.1.0")
        //Glide
        implementation ("com.github.bumptech.glide:glide:4.16.0")
        //lottie
        implementation ("com.airbnb.android:lottie:6.6.6")


    }