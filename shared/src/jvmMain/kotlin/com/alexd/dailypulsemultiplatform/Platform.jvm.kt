package com.alexd.dailypulsemultiplatform

actual class Platform {
    actual val osName: String = "Java ${System.getProperty("java.version")}"
    actual val osVersion: String = System.getProperty("os.version")
    actual val deviceModel: String = "JVM" // JVM doesn't provide a direct way to get device model, so use a placeholder
    actual val density: Int = 0 // Get screen density (DPI)

    actual fun logSystemInfo() {

    }
}
