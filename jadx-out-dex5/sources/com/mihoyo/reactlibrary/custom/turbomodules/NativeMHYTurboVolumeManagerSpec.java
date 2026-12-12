package com.mihoyo.reactlibrary.custom.turbomodules;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class NativeMHYTurboVolumeManagerSpec extends com.facebook.react.bridge.ReactContextBaseJavaModule implements com.facebook.react.turbomodule.core.interfaces.TurboModule {
    public static final java.lang.String NAME = "MHYTurboVolumeManager";

    public NativeMHYTurboVolumeManagerSpec(com.facebook.react.bridge.ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean addVolumeChangeListener(com.facebook.react.bridge.ReadableMap readableMap);

    public final void emitOnVolumeChanged(com.facebook.react.bridge.ReadableMap readableMap) {
        ((com.facebook.react.bridge.BaseJavaModule) this).mEventEmitterCallback.invoke(new java.lang.Object[]{"onVolumeChanged", readableMap});
    }

    @javax.annotation.Nonnull
    public java.lang.String getName() {
        return "MHYTurboVolumeManager";
    }

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean removeVolumeChangeListener(com.facebook.react.bridge.ReadableMap readableMap);
}
