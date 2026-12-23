plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android {
 namespace = "org.oldhacfard.executor"
 compileSdk = 35
 defaultConfig {
  applicationId = "org.oldhacfard.executor"
  minSdk = 29
  targetSdk = 35
  versionCode = 1
  versionName = "1.0.0"
  ndk { abiFilters += listOf("arm64-v8a", "x86_64") }
  externalNativeBuild { cmake { cppFlags += listOf("-std=c++20") } }
 }
 externalNativeBuild { cmake { path = file("src/main/cpp/CMakeLists.txt"); version = "3.22.1" } }
 compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
 kotlinOptions { jvmTarget = "17" }
}
