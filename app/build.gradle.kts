plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }

android {
    namespace = "ai.nexus.assistant"
    compileSdk = 35
    defaultConfig { applicationId = "ai.nexus.assistant"; minSdk = 26; targetSdk = 35; versionCode = 1; versionName = "0.1.0" }
}
