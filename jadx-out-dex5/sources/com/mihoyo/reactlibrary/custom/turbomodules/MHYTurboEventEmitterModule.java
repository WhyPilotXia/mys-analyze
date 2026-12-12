package com.mihoyo.reactlibrary.custom.turbomodules;

@com.facebook.react.module.annotations.ReactModule(name = "MHYTurboEventEmitter")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MHYTurboEventEmitterModule extends com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboEventEmitterSpec {

    @D60.l
    public static final com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboEventEmitterModule.a Companion = new com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboEventEmitterModule.a(null);

    @D60.l
    public static final java.lang.String TAG = "MHYEventEmitterModule";

    @D60.m
    private final at.InterfaceC0518b broadCast;

    @D60.l
    private final android.os.Handler mainHandler;

    @D60.l
    private final com.facebook.react.bridge.ReactApplicationContext reactContext;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MHYTurboEventEmitterModule(@D60.l com.facebook.react.bridge.ReactApplicationContext reactApplicationContext, @D60.m at.InterfaceC0518b interfaceC0518b) {
        super(reactApplicationContext);
        kotlin.jvm.internal.K.p(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
        this.broadCast = interfaceC0518b;
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendEventToJS$lambda$2(com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboEventEmitterModule mHYTurboEventEmitterModule, android.os.Bundle bundle, java.lang.String str) {
        try {
            if (mHYTurboEventEmitterModule.getReactApplicationContext().hasActiveReactInstance()) {
                com.facebook.react.bridge.WritableNativeMap writableNativeMapMakeNativeMap = com.facebook.react.bridge.Arguments.makeNativeMap(bundle);
                kotlin.jvm.internal.K.o(writableNativeMapMakeNativeMap, "makeNativeMap(...)");
                com.facebook.react.bridge.WritableMap writableMapCreateMap = com.facebook.react.bridge.Arguments.createMap();
                writableMapCreateMap.putString("action", str);
                writableMapCreateMap.putMap("data", writableNativeMapMakeNativeMap);
                kotlin.jvm.internal.K.o(writableMapCreateMap, "apply(...)");
                mHYTurboEventEmitterModule.emitOnEventReceived(writableMapCreateMap);
                at.f.a.a(TAG, "成功发送事件到 JS: action=" + str);
            } else {
                at.f.a.a(TAG, "React 实例未激活，无法发送事件: action=" + str);
            }
        } catch (java.lang.Exception e) {
            e.printStackTrace();
            at.f.a.b(TAG, "sendEventToJS 处理失败: " + e.getMessage() + ", action=" + str);
        }
    }

    public final void sendEventToJS(@D60.l final java.lang.String str, @D60.l final android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(str, "action");
        kotlin.jvm.internal.K.p(bundle, "data");
        this.mainHandler.post(new java.lang.Runnable() { // from class: Zs.c
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboEventEmitterModule.sendEventToJS$lambda$2(this.a, bundle, str);
            }
        });
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboEventEmitterSpec
    public boolean sendEventToNative(@D60.m com.facebook.react.bridge.ReadableMap readableMap) {
        at.e eVar;
        java.lang.String strO;
        android.os.Bundle bundle;
        try {
            android.app.Activity currentActivity = this.reactContext.getCurrentActivity();
            if (currentActivity == null) {
                return false;
            }
            int iHashCode = currentActivity.hashCode();
            if (readableMap != null && (strO = (eVar = at.e.a).o(readableMap, "action", null)) != null) {
                com.facebook.react.bridge.ReadableMap readableMapN = at.e.n(eVar, readableMap, "data", null, 2, null);
                if (readableMapN == null || (bundle = at.e.F(eVar, readableMapN, null, 1, null)) == null) {
                    bundle = new android.os.Bundle();
                }
                at.InterfaceC0518b interfaceC0518b = this.broadCast;
                if (interfaceC0518b != null) {
                    interfaceC0518b.d(strO, bundle, iHashCode);
                    return true;
                }
                at.f.a.b(TAG, "sendEventToNative 广播接口未注入，无法发送广播: action=" + strO);
            }
            return false;
        } catch (java.lang.Exception e) {
            at.f.a.b(TAG, "sendEventToNative 处理失败," + e.getMessage());
            return false;
        }
    }
}
