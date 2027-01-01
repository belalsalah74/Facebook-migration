plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android { namespace = "com.belalsalah.facebookmigration"; compileSdk = 36
 compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
 defaultConfig { applicationId = "com.belalsalah.facebookmigration"; minSdk = 26; targetSdk = 35; versionCode = 1; versionName = "0.1.0" } }
