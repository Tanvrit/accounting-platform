rootProject.name = "accounting"

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        gradlePluginPortal()
        mavenLocal()
    }
}

@Suppress("UnstableApiUsage")
dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        // com.tanvrit resolves ONLY from the Tanvrit SDK proxy (no credentials
        // required) and, last, mavenLocal; no other repository is ever asked for
        // it. Gradle tries repositories in order, and a host that errors instead
        // of answering 404 fails the lookup even when a later repository has the
        // artifact, so a Google/jitpack/Central blip used to fail SDK resolution.
        // Remote first: a stale ~/.m2 copy of a coordinate that is already
        // published must never shadow the bytes CI resolves from maven.tanvrit.com
        // (that is how a local build goes green against artifacts CI will never
        // see); an unpublished version 404s on the remote and falls through to
        // mavenLocal for local SDK iteration.
        exclusiveContent {
            forRepositories(
                maven { url = uri("https://maven.tanvrit.com") },
                mavenLocal(),
            )
            filter { includeGroupAndSubgroups("com.tanvrit") }
        }
    }
}

include(":composeApp")
