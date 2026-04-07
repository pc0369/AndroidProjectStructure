// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.hilt) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.secrets) apply false
}
tasks {
    // Register a task named "clean" of type Delete
    register("clean", Delete::class) {

        // Delete the build directory of the root project
        // This removes all compiled files and build outputs
        delete(rootProject.buildDir)
    }
}