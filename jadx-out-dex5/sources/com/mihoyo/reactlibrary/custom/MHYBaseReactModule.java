package com.mihoyo.reactlibrary.custom;

@Ky.l(message = "需要改造为turboModule")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class MHYBaseReactModule extends com.facebook.react.bridge.ReactContextBaseJavaModule {

    @D60.l
    public static final com.mihoyo.reactlibrary.custom.MHYBaseReactModule.a Companion = new com.mihoyo.reactlibrary.custom.MHYBaseReactModule.a(null);
    public static final int REACT_ERROR_INPUT_CODE = 1002;

    @D60.l
    public static final java.lang.String REACT_ERROR_INPUT_MSG = "REACT_ERROR_INPUT";
    public static final int REACT_ERROR_RESULT_NULL = 1004;

    @D60.l
    public static final java.lang.String REACT_ERROR_RESULT_NULL_MSG = "REACT_ERROR_RESULT_NULL";
    public static final int REACT_ERROR_UNKNOWN_CODE = 1001;

    @D60.l
    public static final java.lang.String REACT_ERROR_UNKNOWN_MSG = "REACT_ERROR_UNKNOWN";
    public static final int REACT_ERROR_USER_CANCEL = 1003;

    @D60.l
    public static final java.lang.String REACT_ERROR_USER_CANCEL_MSG = "REACT_ERROR_USER_CANCEL";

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
    public MHYBaseReactModule(@D60.l com.facebook.react.bridge.ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        kotlin.jvm.internal.K.p(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onSuccess$default(com.mihoyo.reactlibrary.custom.MHYBaseReactModule mHYBaseReactModule, com.facebook.react.bridge.Promise promise, java.util.Map map, int i, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSuccess");
        }
        if ((i & 2) != 0) {
            map = new java.util.LinkedHashMap();
        }
        mHYBaseReactModule.onSuccess(promise, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.facebook.react.bridge.WritableNativeMap onSuccessSync$default(com.mihoyo.reactlibrary.custom.MHYBaseReactModule mHYBaseReactModule, java.util.Map map, int i, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSuccessSync");
        }
        if ((i & 1) != 0) {
            map = new java.util.LinkedHashMap();
        }
        return mHYBaseReactModule.onSuccessSync(map);
    }

    @D60.m
    public final android.app.Activity getMCurrentActivity() {
        return getReactApplicationContext().getCurrentActivity();
    }

    public void onError(@D60.l com.facebook.react.bridge.Promise promise, @D60.l java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(promise, "promise");
        kotlin.jvm.internal.K.p(th, "e");
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        linkedHashMap.put("retcode", 1001);
        java.lang.String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        linkedHashMap.put("message", message);
        linkedHashMap.put("data", null);
        com.facebook.react.bridge.WritableNativeMap writableNativeMapMakeNativeMap = com.facebook.react.bridge.Arguments.makeNativeMap(linkedHashMap);
        kotlin.jvm.internal.K.o(writableNativeMapMakeNativeMap, "makeNativeMap(...)");
        promise.resolve(writableNativeMapMakeNativeMap);
    }

    @D60.l
    public com.facebook.react.bridge.WritableNativeMap onErrorSync(@D60.m java.lang.String str, int i) {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        linkedHashMap.put("retcode", java.lang.Integer.valueOf(i));
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("message", str);
        linkedHashMap.put("data", null);
        com.facebook.react.bridge.WritableNativeMap writableNativeMapMakeNativeMap = com.facebook.react.bridge.Arguments.makeNativeMap(linkedHashMap);
        kotlin.jvm.internal.K.o(writableNativeMapMakeNativeMap, "makeNativeMap(...)");
        return writableNativeMapMakeNativeMap;
    }

    public void onSuccess(@D60.l com.facebook.react.bridge.Promise promise, @D60.l java.util.Map<java.lang.String, java.lang.Object> map) {
        kotlin.jvm.internal.K.p(promise, "promise");
        kotlin.jvm.internal.K.p(map, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT);
        try {
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
            linkedHashMap.put("retcode", 0);
            linkedHashMap.put("data", map);
            linkedHashMap.put("message", Mt.f.b);
            com.facebook.react.bridge.WritableNativeMap writableNativeMapMakeNativeMap = com.facebook.react.bridge.Arguments.makeNativeMap(linkedHashMap);
            kotlin.jvm.internal.K.o(writableNativeMapMakeNativeMap, "makeNativeMap(...)");
            promise.resolve(writableNativeMapMakeNativeMap);
        } catch (java.lang.Exception e) {
            onError(promise, e);
        }
    }

    @D60.l
    public com.facebook.react.bridge.WritableNativeMap onSuccessSync(@D60.l java.util.Map<java.lang.String, java.lang.Object> map) {
        kotlin.jvm.internal.K.p(map, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT);
        try {
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
            linkedHashMap.put("retcode", 0);
            linkedHashMap.put("data", map);
            linkedHashMap.put("message", Mt.f.b);
            com.facebook.react.bridge.WritableNativeMap writableNativeMapMakeNativeMap = com.facebook.react.bridge.Arguments.makeNativeMap(linkedHashMap);
            kotlin.jvm.internal.K.o(writableNativeMapMakeNativeMap, "makeNativeMap(...)");
            return writableNativeMapMakeNativeMap;
        } catch (java.lang.Exception e) {
            return onErrorSync(e);
        }
    }

    @D60.l
    public com.facebook.react.bridge.WritableNativeMap onErrorSync(@D60.l java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(th, "e");
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        linkedHashMap.put("retcode", 1001);
        java.lang.String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        linkedHashMap.put("message", message);
        linkedHashMap.put("data", null);
        com.facebook.react.bridge.WritableNativeMap writableNativeMapMakeNativeMap = com.facebook.react.bridge.Arguments.makeNativeMap(linkedHashMap);
        kotlin.jvm.internal.K.o(writableNativeMapMakeNativeMap, "makeNativeMap(...)");
        return writableNativeMapMakeNativeMap;
    }

    public void onError(@D60.l com.facebook.react.bridge.Promise promise, @D60.m java.lang.String str, int i) {
        kotlin.jvm.internal.K.p(promise, "promise");
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        linkedHashMap.put("retcode", java.lang.Integer.valueOf(i));
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("message", str);
        linkedHashMap.put("data", null);
        com.facebook.react.bridge.WritableNativeMap writableNativeMapMakeNativeMap = com.facebook.react.bridge.Arguments.makeNativeMap(linkedHashMap);
        kotlin.jvm.internal.K.o(writableNativeMapMakeNativeMap, "makeNativeMap(...)");
        promise.resolve(writableNativeMapMakeNativeMap);
    }
}
