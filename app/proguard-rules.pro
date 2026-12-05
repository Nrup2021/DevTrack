# DevTrack ProGuard / R8 Keep Rules

# Kotlinx Serialization
-keepattributes *Annotation*, InnerClasses, Signature
-keepclassmembers class * {
    @kotlinx.serialization.Serializable <fields>;
}
-keepclassmembers class * {
    @kotlinx.serialization.SerialName <fields>;
}
-keep,allowobfuscation @kotlinx.serialization.Serializable class *
-keepclassmembers class * {
    kotlinx.serialization.KSerializer *;
}

# Room Database
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-keep @androidx.room.Dao class *
-keepclassmembers class * {
    @androidx.room.* <methods>;
}

# Hilt / Dagger
-keep @dagger.hilt.android.HiltAndroidApp class *
-keep @dagger.hilt.android.AndroidEntryPoint class *
-keep @androidx.hilt.work.HiltWorker class *
-keepclassmembers class * {
    @dagger.assisted.AssistedInject <init>(...);
}

# Retrofit
-keepattributes Signature
-keepattributes *Annotation*
-keep class com.nrup.devtrack.core.network.api.** { *; }
-keep class com.nrup.devtrack.core.network.dto.** { *; }
