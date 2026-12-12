package com.mihoyo.reactlibrary.custom.turbomodules;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class NativeMHYTurboLoginSpec extends com.facebook.react.bridge.ReactContextBaseJavaModule implements com.facebook.react.turbomodule.core.interfaces.TurboModule {
    public static final java.lang.String NAME = "MHYTurboLogin";

    public NativeMHYTurboLoginSpec(com.facebook.react.bridge.ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod
    public abstract void getCookieToken(com.facebook.react.bridge.ReadableMap readableMap, com.facebook.react.bridge.Promise promise);

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod(isBlockingSynchronousMethod = true)
    public abstract com.facebook.react.bridge.WritableMap getLoginInfo(com.facebook.react.bridge.ReadableMap readableMap);

    @javax.annotation.Nonnull
    public java.lang.String getName() {
        return NAME;
    }

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod(isBlockingSynchronousMethod = true)
    public abstract com.facebook.react.bridge.WritableMap getUserInfo(com.facebook.react.bridge.ReadableMap readableMap);

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod
    public abstract void login(com.facebook.react.bridge.ReadableMap readableMap, com.facebook.react.bridge.Promise promise);
}
