package com.mihoyo.reactlibrary.custom.turbomodules;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class NativeMHYTurboCookiesSpec extends com.facebook.react.bridge.ReactContextBaseJavaModule implements com.facebook.react.turbomodule.core.interfaces.TurboModule {
    public static final java.lang.String NAME = "MHYTurboCookies";

    public NativeMHYTurboCookiesSpec(com.facebook.react.bridge.ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod(isBlockingSynchronousMethod = true)
    public abstract com.facebook.react.bridge.WritableMap getCookies(java.lang.String str);

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod
    public abstract void getCookiesUseWebKit(java.lang.String str, com.facebook.react.bridge.Promise promise);

    @javax.annotation.Nonnull
    public java.lang.String getName() {
        return "MHYTurboCookies";
    }

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean setCookie(java.lang.String str, com.facebook.react.bridge.ReadableMap readableMap, @javax.annotation.Nullable java.lang.Boolean bool);
}
