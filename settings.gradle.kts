dependencyResolutionManagement {
    versionCatalogs {
        create("sharedLibs") {
            from(files("neb-shared/gradle/shared.libs.versions.toml"))
        }
    }
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}

include(":app")
includeBuild("neb-shared") {
    dependencySubstitution {
        substitute(module("de.nanogiants.nebula:nebula-shared")).using(project(":shared"))
    }
}
