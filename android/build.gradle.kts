plugins {
    id("com.android.library")
}

allprojects {
    repositories {
        gradlePluginPortal()
        google()
        mavenCentral()
    }
}

group = "com.victorblaess.native_flutter_proxy"

android {
    namespace = "com.victorblaess.native_flutter_proxy"
    ndkVersion = "27.3.13750724"
    compileSdk = 36

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    defaultConfig {
        minSdk = 23
    }

    lint {
        disable.add("InvalidPackage")
    }
}
