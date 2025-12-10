// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
  alias(libs.plugins.android.application) apply false
  id("org.jetbrains.kotlin.android") version "2.2.21" apply false
  id("com.google.firebase.crashlytics") version "3.0.6" apply false
}