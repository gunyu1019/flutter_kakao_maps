group = "kr.yhs.flutter_kakao_maps"

version = "1.0-SNAPSHOT"

buildscript {
  val kotlinVersion = "2.3.20"
  repositories {
    google()
    mavenCentral()
  }
  dependencies {
    classpath("com.android.tools.build:gradle:9.0.1")
    classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:$kotlinVersion")
  }
}

rootProject.allprojects {
  repositories {
    google()
    mavenCentral()
    maven { url = uri("https://devrepo.kakao.com/nexus/repository/kakaomap-releases/") }
  }
}

plugins { id("com.android.library") }

android {
  namespace = "kr.yhs.flutter_kakao_maps"
  compileSdk = 34

  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
  }

  sourceSets { getByName("main") { java.srcDirs("src/main/kotlin") } }

  defaultConfig { minSdk = 23 }
}

kotlin { compilerOptions { jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_1_8 } }

dependencies {
  "implementation"("com.kakao.maps.open:android:2.15.2")
  // "implementation"(files("libs/flutter.jar"))
}
