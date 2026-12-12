package com.mihoyo.reactlibrary.custom.turbomodules;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class NativeMHYTurboImageUtilsSpec extends com.facebook.react.bridge.ReactContextBaseJavaModule implements com.facebook.react.turbomodule.core.interfaces.TurboModule {
    public static final java.lang.String NAME = "MHYTurboImageUtils";

    public NativeMHYTurboImageUtilsSpec(com.facebook.react.bridge.ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod
    public abstract void getDominantColor(com.facebook.react.bridge.ReadableMap readableMap, com.facebook.react.bridge.Promise promise);

    @javax.annotation.Nonnull
    public java.lang.String getName() {
        return "MHYTurboImageUtils";
    }
}
