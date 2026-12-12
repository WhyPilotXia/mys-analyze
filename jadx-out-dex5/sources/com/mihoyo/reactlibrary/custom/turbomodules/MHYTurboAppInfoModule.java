package com.mihoyo.reactlibrary.custom.turbomodules;

@com.facebook.react.module.annotations.ReactModule(name = "MHYTurboAppInfo")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MHYTurboAppInfoModule extends com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboAppInfoSpec {

    @D60.l
    private final com.facebook.react.bridge.ReactApplicationContext reactContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MHYTurboAppInfoModule(@D60.l com.facebook.react.bridge.ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        kotlin.jvm.internal.K.p(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboAppInfoSpec
    @D60.m
    public com.facebook.react.bridge.WritableMap getAppInfo(@D60.m com.facebook.react.bridge.ReadableMap readableMap) {
        java.util.Map<java.lang.String, java.lang.Object> mapG0;
        android.content.ComponentCallbacks2 currentActivity = this.reactContext.getCurrentActivity();
        Ys.a aVar = currentActivity instanceof Ys.a ? (Ys.a) currentActivity : null;
        return (aVar == null || (mapG0 = aVar.G0(readableMap)) == null) ? at.h.a.e(1004, "REACT_ERROR_RESULT_NULL") : at.h.a.l(mapG0);
    }
}
