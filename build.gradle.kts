// Top-level build.gradle.kts

plugins {
    // keep your existing aliases if you use version catalogs
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false

    // expose google-services plugin to subprojects but don't apply at root
    id("com.google.gms.google-services") version "4.3.15" apply false
}

buildscript {
    // usually not required with pluginManagement + plugin id above, but kept empty if needed
}
