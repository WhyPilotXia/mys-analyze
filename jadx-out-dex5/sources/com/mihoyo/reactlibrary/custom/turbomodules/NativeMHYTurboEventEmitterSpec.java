package com.mihoyo.reactlibrary.custom.turbomodules;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class NativeMHYTurboEventEmitterSpec extends com.facebook.react.bridge.ReactContextBaseJavaModule implements com.facebook.react.turbomodule.core.interfaces.TurboModule {
    public static final java.lang.String NAME = "MHYTurboEventEmitter";

    public NativeMHYTurboEventEmitterSpec(com.facebook.react.bridge.ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    public final void emitOnEventReceived(com.facebook.react.bridge.ReadableMap readableMap) {
        ((com.facebook.react.bridge.BaseJavaModule) this).mEventEmitterCallback.invoke(new java.lang.Object[]{"onEventReceived", readableMap});
    }

    @javax.annotation.Nonnull
    public java.lang.String getName() {
        return "MHYTurboEventEmitter";
    }

    @com.facebook.proguard.annotations.DoNotStrip
    @com.facebook.react.bridge.ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean sendEventToNative(com.facebook.react.bridge.ReadableMap readableMap);
}
