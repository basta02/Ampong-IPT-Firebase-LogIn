// -------------------------------------------------------------
// File: build.gradle.kts (Project-level)
// -------------------------------------------------------------

// ⭐ MUST BE AT THE VERY TOP — Firebase requires this
buildscript {
    dependencies {
        classpath("com.google.gms:google-services:4.4.2")
    }
}

// ⭐ These are plugin declarations from your version catalog
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.google.gms.google.services) apply false
}
