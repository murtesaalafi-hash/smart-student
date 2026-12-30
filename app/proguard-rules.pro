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
-keepattributes SourceFile,LineNumberTable
-keepattributes Signature,InnerClasses,EnclosingMethod,RuntimeVisibleAnnotations,AnnotationDefault

# Keep entry Activity and Jetpack ViewModels created via reflective factories
-keep public class com.example.MainActivity { *; }
-keep class * extends androidx.lifecycle.ViewModel {
    public <init>(...);
}
-keep class * extends androidx.lifecycle.AndroidViewModel {
    public <init>(android.app.Application, ...);
}

# Keep app data models, localization, persisted UI state, ViewModel, and AI index types
-keep class com.example.model.** { *; }
-keep class com.example.ai.IndexedKnowledgeEntry { *; }
-keep class com.example.ai.PendingSyncTaskRecord { *; }
-keep class com.example.ui.localization.** { *; }
-keep class com.example.ui.SmartStudentViewModel { *; }
-keep class com.example.ui.SmartStudentUiState { *; }

# Annotation-driven keeps (Moshi, AndroidX Keep, Firestore)
-keep @androidx.annotation.Keep class * { *; }
-keepclassmembers class * {
    @androidx.annotation.Keep *;
}
-keepclassmembers,allowobfuscation class * {
    @com.squareup.moshi.Json *;
}
-keep @com.squareup.moshi.JsonClass class * { *; }

# Coroutines & ServiceLoader safety on Android 7-16
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
-keep class kotlinx.coroutines.android.AndroidDispatcherFactory { *; }
-keep class kotlinx.coroutines.android.AndroidExceptionPreHandler { *; }
-keepclassmembers class kotlinx.coroutines.** {
    volatile <fields>;
}
-dontwarn kotlinx.coroutines.debug.**
-dontwarn sun.misc.**

# gRPC / OkHttp / Protobuf ServiceLoader providers required by Firebase Firestore
-keep class * extends io.grpc.ManagedChannelProvider { *; }
-keep class * extends io.grpc.LoadBalancerProvider { *; }
-keep class * extends io.grpc.NameResolverProvider { *; }
-keep class * extends io.grpc.ServerProvider { *; }
-keep class io.grpc.okhttp.OkHttpChannelProvider { *; }
-keep class io.grpc.okhttp.OkHttpServerProvider { *; }
-keep class io.grpc.internal.DnsNameResolverProvider { *; }
-keep class io.grpc.internal.PickFirstLoadBalancerProvider { *; }
-keep class io.grpc.util.OutlierDetectionLoadBalancerProvider { *; }
-keep class io.grpc.util.SecretRoundRobinLoadBalancerProvider$Provider { *; }
-keepclassmembers class * extends com.google.protobuf.GeneratedMessageLite {
    <fields>;
}
-dontwarn io.grpc.**
-dontwarn com.google.protobuf.**

# Firebase Auth / Firestore / Functions safety
-keepclassmembers class * {
    @com.google.firebase.firestore.PropertyName *;
    @com.google.firebase.firestore.IgnoreExtraProperties *;
    @com.google.firebase.firestore.ServerTimestamp *;
}
-keep class com.google.firebase.components.** { *; }
-keep class com.google.firebase.provider.FirebaseInitProvider { *; }
-dontwarn androidx.credentials.**
-dontwarn com.google.firebase.**
-dontwarn com.google.android.gms.**

# WebView clients
-keepclassmembers class * extends android.webkit.WebViewClient { *; }
-keepclassmembers class * extends android.webkit.WebChromeClient { *; }

# Third-party HTTP warnings suppression
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn retrofit2.**
