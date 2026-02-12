plugins {
    //trick: for the same plugin versions in all sub-modules
    alias(sharedLibs.plugins.androidLibrary).apply(false)
    alias(sharedLibs.plugins.androidApplication).apply(false)
    alias(sharedLibs.plugins.kotlinMultiplatform).apply(false)
    alias(sharedLibs.plugins.kotlinAndroid).apply(false)
    alias(sharedLibs.plugins.io.sentry.android.gradle).apply(false)
}

buildscript {
    repositories {
        google()
        mavenCentral()
    }
}