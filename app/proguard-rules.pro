# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile

# @Keep annotation is android specific and thus cannot be added in shared code
# (libraries also should not add this annotation themselves, so we need to add them manually here)
# The following enums are used as navigation arguments and their fields need to be explicitly kept
-keep class de.unisiegen.nebula.ui.screens.article.Article { <fields>;}

-keep class io.ktor.** { *; }

-dontwarn io.ktor.**
-dontwarn org.slf4j.impl.StaticLoggerBinder
-dontwarn org.slf4j.impl.StaticMDCBinder