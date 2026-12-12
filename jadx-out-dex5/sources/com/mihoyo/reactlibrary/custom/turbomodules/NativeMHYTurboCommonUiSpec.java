package com.mihoyo.reactlibrary.custom.turbomodules;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class NativeMHYTurboCommonUiSpec extends com.facebook.react.bridge.ReactContextBaseJavaModule implements com.facebook.react.turbomodule.core.interfaces.TurboModule {
    public static final java.lang.String NAME = "MHYTurboCommonUi";

    public NativeMHYTurboCommonUiSpec(com.facebook.react.bridge.ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @javax.annotation.Nonnull
    public java.lang.String getName() {
        return "MHYTurboCommonUi";
    }

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod
    public abstract void hideLoading(com.facebook.react.bridge.ReadableMap readableMap);

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod
    public abstract void setPopGestureEnabled(com.facebook.react.bridge.ReadableMap readableMap);

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod
    public abstract void showLoading(com.facebook.react.bridge.ReadableMap readableMap);

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod
    public abstract void showToast(com.facebook.react.bridge.ReadableMap readableMap);
}
