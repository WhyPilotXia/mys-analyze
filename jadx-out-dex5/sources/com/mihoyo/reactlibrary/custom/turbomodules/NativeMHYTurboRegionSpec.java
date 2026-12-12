package com.mihoyo.reactlibrary.custom.turbomodules;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class NativeMHYTurboRegionSpec extends com.facebook.react.bridge.ReactContextBaseJavaModule implements com.facebook.react.turbomodule.core.interfaces.TurboModule {
    public static final java.lang.String NAME = "MHYTurboRegion";

    public NativeMHYTurboRegionSpec(com.facebook.react.bridge.ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @javax.annotation.Nonnull
    public java.lang.String getName() {
        return NAME;
    }

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod(isBlockingSynchronousMethod = true)
    public abstract com.facebook.react.bridge.WritableMap getRegionRoleInfo(com.facebook.react.bridge.ReadableMap readableMap);

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod
    public abstract void showRegionRoleDialog(com.facebook.react.bridge.ReadableMap readableMap, com.facebook.react.bridge.Promise promise);
}
