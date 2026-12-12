package com.mihoyo.reactlibrary.custom.turbomodules;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class NativeMHYTurboShareSpec extends com.facebook.react.bridge.ReactContextBaseJavaModule implements com.facebook.react.turbomodule.core.interfaces.TurboModule {
    public static final java.lang.String NAME = "MHYTurboShare";

    public NativeMHYTurboShareSpec(com.facebook.react.bridge.ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @javax.annotation.Nonnull
    public java.lang.String getName() {
        return NAME;
    }

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod
    public abstract void share(com.facebook.react.bridge.ReadableMap readableMap, com.facebook.react.bridge.Promise promise);
}
