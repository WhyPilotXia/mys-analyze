package com.mihoyo.reactlibrary.custom.turbomodules;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class NativeMHYTurboTrackSpec extends com.facebook.react.bridge.ReactContextBaseJavaModule implements com.facebook.react.turbomodule.core.interfaces.TurboModule {
    public static final java.lang.String NAME = "MHYTurboTrack";

    public NativeMHYTurboTrackSpec(com.facebook.react.bridge.ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod
    public abstract void apmTrack(com.facebook.react.bridge.ReadableMap readableMap);

    @javax.annotation.Nonnull
    public java.lang.String getName() {
        return NAME;
    }

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod
    public abstract void trackButtonClick_hyl(com.facebook.react.bridge.ReadableMap readableMap);

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod
    public abstract void trackDisplayExposure_hyl(com.facebook.react.bridge.ReadableMap readableMap);

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod
    public abstract void trackViewExposure_hyl(com.facebook.react.bridge.ReadableMap readableMap);

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod
    public abstract void track_mys(com.facebook.react.bridge.ReadableMap readableMap);

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod
    public abstract void updatePageInfo_hyl(com.facebook.react.bridge.ReadableMap readableMap);
}
