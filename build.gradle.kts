// Top-Level build.gradle.kts

plugins {
    // Version catalog plugin aliases
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false

    // Expose Google Services plugin to submodules
    id("com.google.gms.google-services") version "4.3.15" apply false
}

buildscript {
    // Usually empty because we use pluginManagement above.
}
