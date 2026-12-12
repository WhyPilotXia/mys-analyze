package com.mihoyo.reactlibrary.custom.turbomodules;

@com.facebook.react.module.annotations.ReactModule(name = "MHYTurboReactLoad")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MHYTurboReactLoadModule extends com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboReactLoadSpec {

    @D60.l
    private final com.facebook.react.bridge.ReactApplicationContext reactContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MHYTurboReactLoadModule(@D60.l com.facebook.react.bridge.ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        kotlin.jvm.internal.K.p(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboReactLoadSpec
    public void reportReactTTI(@D60.m com.facebook.react.bridge.ReadableMap readableMap) {
        android.content.ComponentCallbacks2 currentActivity = this.reactContext.getCurrentActivity();
        Ys.a aVar = currentActivity instanceof Ys.a ? (Ys.a) currentActivity : null;
        if (aVar != null) {
            aVar.r3(readableMap);
        }
    }
}
