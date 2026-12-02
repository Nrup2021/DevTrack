# AI & Android Skills Learning Log

## Applied Skills Log
- **`agp-9-upgrade`**:
  - Learned AGP 9 built-in Kotlin feature: AGP 9 automatically configures Kotlin support for `com.android.application`, requiring removal of redundant `org.jetbrains.kotlin.android` plugin application.
  - Learned Hilt compatibility rule: Hilt version `2.59.2` or higher is required for compatibility with AGP 9 variant API.
  - Learned sourceSets flag: `android.disallowKotlinSourceSets=false` in `gradle.properties` resolves KSP source registration in AGP 9.

## Gemini Agent Mode Workflow Insights
- Multi-file configuration changes are efficiently validated via Gradle build execution.
- IDE error messages provide precise diagnostic feedback for version catalog mismatch or missing plugin dependencies.
