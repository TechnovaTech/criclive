-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

-keep class com.nextzen.cricketbuzz.base.** { *; }
-keep class com.nextzen.cricketbuzz.data.models.** { *; }
-keep class com.nextzen.cricketbuzz.utils.** { *; }
-keep class com.nextzen.cricketbuzz.ui.** { *; }
-keep class com.google.firebase.** { *; }

-keep class androidx.constraintlayout.motion.widget.** { *; }
-keep class androidx.constraintlayout.widget.** { *; }
-keepclassmembers class * {
    @androidx.constraintlayout.widget.* <fields>;
    @androidx.constraintlayout.widget.* <methods>;
}

# Keep entry points to the application (e.g., activities, services, receivers)
-keep public class * extends android.app.Activity
-keep public class * extends android.app.Service
-keep public class * extends android.os.**
-keep public class * extends android.content.BroadcastReceiver

-keep class com.facebook.** { *; }
-keep class com.bumptech.** { *; }
-keep class com.google.** { *; }
-keep class org.apache.** { *; }
# Keep the R class
-keepclassmembers class **.R$* {
    public static <fields>;
}

# Keep generic signature of Call, Response (R8 full mode strips signatures from non-kept items).
-keep,allowobfuscation,allowshrinking interface retrofit2.Call
-keep,allowobfuscation,allowshrinking class retrofit2.Response

-keep,allowobfuscation,allowshrinking class kotlin.coroutines.Continuation

-dontwarn javax.lang.model.element.Modifier
-dontwarn com.google.api.client.http.**
-dontwarn org.joda.time.**

-dontwarn java.nio.file.*
-dontwarn okio.**
-dontwarn org.conscrypt.**
-dontwarn org.bouncycastle.**
-dontwarn org.openjsse.**
# Retrofit
-keep class retrofit2.** { *; }
-keep class okhttp3.** { *; }
-keep class javax.annotation.** { *; }
-dontwarn okhttp3.**

# RxJava
-keep class io.reactivex.** { *; }
-dontwarn io.reactivex.**

# Retain the method annotations
-keepattributes Signature
-keepattributes RuntimeVisibleAnnotations

# For RxJava2CallAdapterFactory
-keepclassmembers class * {
    @retrofit2.http.* <methods>;
}
# OkHttp
-keepattributes Signature
-keepattributes *Annotation*
-keep class com.squareup.okhttp.** { *; }
-keep class carbon.** { *; }
-keep interface com.squareup.okhttp.** { *; }
-dontwarn com.squareup.okhttp.**

# Keep the BuildConfig class
-keepclassmembers class **.BuildConfig {
    public static <fields>;
}
# Keep the application class
-keep class com.nextzen.cricketbuzz.MvpApplication {
    <methods>;
}
-keepclassmembers class * implements java.io.Serializable {
    static final long serialVersionUID;
    private static final java.io.ObjectStreamField[] serialPersistentFields;
    private void writeObject(java.io.ObjectOutputStream);
    private void readObject(java.io.ObjectInputStream);
    java.lang.Object writeReplace();
    java.lang.Object readResolve();
}