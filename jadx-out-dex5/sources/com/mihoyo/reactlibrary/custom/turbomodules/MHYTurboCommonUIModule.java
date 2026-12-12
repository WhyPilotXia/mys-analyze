package com.mihoyo.reactlibrary.custom.turbomodules;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MHYTurboCommonUIModule extends com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboCommonUiSpec {

    @D60.l
    private final com.facebook.react.bridge.ReactApplicationContext reactContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MHYTurboCommonUIModule(@D60.l com.facebook.react.bridge.ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        kotlin.jvm.internal.K.p(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboCommonUiSpec
    public void hideLoading(@D60.m com.facebook.react.bridge.ReadableMap readableMap) {
        android.content.ComponentCallbacks2 currentActivity = this.reactContext.getCurrentActivity();
        Ys.a aVar = currentActivity instanceof Ys.a ? (Ys.a) currentActivity : null;
        if (aVar != null) {
            aVar.d1(null);
        }
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboCommonUiSpec
    public void setPopGestureEnabled(@D60.m com.facebook.react.bridge.ReadableMap readableMap) {
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboCommonUiSpec
    public void showLoading(@D60.m com.facebook.react.bridge.ReadableMap readableMap) {
        android.content.ComponentCallbacks2 currentActivity = this.reactContext.getCurrentActivity();
        Ys.a aVar = currentActivity instanceof Ys.a ? (Ys.a) currentActivity : null;
        if (aVar != null) {
            aVar.x1(null);
        }
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboCommonUiSpec
    public void showToast(@D60.m com.facebook.react.bridge.ReadableMap readableMap) {
        android.content.ComponentCallbacks2 currentActivity = this.reactContext.getCurrentActivity();
        Ys.a aVar = currentActivity instanceof Ys.a ? (Ys.a) currentActivity : null;
        if (aVar != null) {
            aVar.Y0(readableMap);
        }
    }
}
