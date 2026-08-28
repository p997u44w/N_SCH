pluginManagement {
    val flutterSdkPath = run {
        val properties = java.util.Properties()
        file("local.properties").inputStream().use { properties.load(it) }
        val flutterSdkPath = properties.getProperty("flutter.sdk")
        require(flutterSdkPath != null) { "flutter.sdk not set in local.properties" }
        flutterSdkPath
    }

    includeBuild("$flutterSdkPath/packages/flutter_tools/gradle")

    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    // نسخه‌های عمداً پایدار و قدیمی‌تر انتخاب شدن (نه آخرین نسخه) چون قطعا
    // رو مخازن Google/Maven موجودن و کمتر دچار خطای "not found" یا نیاز به
    // اینترنت پرسرعت برای دانلود می‌شن. اگه بازم گیر داد، تقریبا قطعیه که
    // مشکل شبکه‌ست (فیلترینگ dl.google.com)، نه تنظیمات این فایل.
    id("dev.flutter.flutter-plugin-loader") version "1.0.0"
    id("com.android.application") version "8.3.2" apply false
    id("org.jetbrains.kotlin.android") version "1.9.22" apply false
}

include(":app")
