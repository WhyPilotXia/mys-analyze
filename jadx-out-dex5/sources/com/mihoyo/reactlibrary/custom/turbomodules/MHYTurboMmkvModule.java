package com.mihoyo.reactlibrary.custom.turbomodules;

@com.facebook.react.module.annotations.ReactModule(name = "MHYTurboMmkv")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MHYTurboMmkvModule extends com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboMmkvSpec {

    @D60.l
    public static final com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboMmkvModule.a Companion = new com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboMmkvModule.a(null);

    @D60.l
    public static final java.lang.String MMKV_ID = "mhy_mmkv_id";

    @D60.l
    private static final java.lang.String TAG = "MHYTurboMmkvModule";

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MHYTurboMmkvModule(@D60.l com.facebook.react.bridge.ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        kotlin.jvm.internal.K.p(reactApplicationContext, "reactContext");
        try {
            com.tencent.mmkv.MMKV.initialize(reactApplicationContext);
            at.f.a.a(TAG, "MMKV 初始化成功: ID=mhy_mmkv_id");
        } catch (java.lang.Exception e) {
            at.f.a.b(TAG, " MMKV 初始化失败: " + e.getMessage());
        }
    }

    private final com.tencent.mmkv.MMKV getMMKVInstance() {
        com.tencent.mmkv.MMKV mmkvMmkvWithID = com.tencent.mmkv.MMKV.mmkvWithID(MMKV_ID);
        kotlin.jvm.internal.K.o(mmkvMmkvWithID, "mmkvWithID(...)");
        return mmkvMmkvWithID;
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboMmkvSpec
    public boolean clear() {
        at.f fVar = at.f.a;
        fVar.a(TAG, "clear() 同步方法被调用");
        try {
            getMMKVInstance().clearAll();
            fVar.a(TAG, "clear() 成功: 已清空所有数据");
            return true;
        } catch (java.lang.Exception e) {
            at.f.a.b(TAG, "clear() 异常:" + e.getMessage());
            return false;
        }
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboMmkvSpec
    @D60.m
    public java.lang.Boolean getBoolean(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "key");
        at.f fVar = at.f.a;
        fVar.a(TAG, "getBoolean() 同步方法被调用: key=" + str);
        java.lang.Boolean boolValueOf = null;
        try {
            if (str.length() == 0) {
                fVar.b(TAG, "getBoolean() 错误: key 不能为空");
            } else {
                boolean zDecodeBool = getMMKVInstance().decodeBool(str, false);
                fVar.a(TAG, "getBoolean() 结果: key=" + str + ", value=" + zDecodeBool);
                boolValueOf = java.lang.Boolean.valueOf(zDecodeBool);
            }
        } catch (java.lang.Exception e) {
            at.f.a.b(TAG, "getBoolean() 异常:" + e.getMessage());
        }
        return boolValueOf;
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboMmkvSpec
    @D60.m
    public java.lang.Double getNumber(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "key");
        at.f fVar = at.f.a;
        fVar.a(TAG, "getNumber() 同步方法被调用: key=" + str);
        java.lang.Double dValueOf = null;
        try {
            if (str.length() == 0) {
                fVar.b(TAG, "getNumber() 错误: key 不能为空");
            } else {
                double dDecodeDouble = getMMKVInstance().decodeDouble(str, 0.0d);
                fVar.a(TAG, "getNumber() 结果: key=" + str + ", value=" + dDecodeDouble);
                dValueOf = java.lang.Double.valueOf(dDecodeDouble);
            }
        } catch (java.lang.Exception e) {
            at.f.a.b(TAG, "getNumber() 异常:" + e.getMessage());
        }
        return dValueOf;
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboMmkvSpec
    @D60.m
    public java.lang.String getString(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "key");
        java.lang.String str2 = null;
        try {
            if (str.length() == 0) {
                at.f.a.b(TAG, "getString() 错误: key 不能为空");
            } else {
                java.lang.String strDecodeString = getMMKVInstance().decodeString(str, (java.lang.String) null);
                at.f.a.a(TAG, "getString() 结果: key=" + str + ", value=" + strDecodeString);
                str2 = strDecodeString;
            }
        } catch (java.lang.Exception e) {
            at.f.a.b(TAG, "getString() 异常:" + e.getMessage());
        }
        return str2;
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboMmkvSpec
    public void getStringAsync(@D60.l java.lang.String str, @D60.l com.facebook.react.bridge.Promise promise) {
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(promise, "promise");
        at.f fVar = at.f.a;
        fVar.a(TAG, "getStringAsync() 异步方法被调用: key=" + str);
        try {
            if (str.length() == 0) {
                fVar.b(TAG, "getStringAsync() 错误: key 不能为空");
                promise.reject("INPUT_ERROR", "key 不能为空");
                return;
            }
            java.lang.String strDecodeString = getMMKVInstance().decodeString(str, (java.lang.String) null);
            fVar.a(TAG, "getStringAsync() 结果: key=" + str + ", value=" + strDecodeString);
            com.facebook.react.bridge.WritableNativeMap writableNativeMap = new com.facebook.react.bridge.WritableNativeMap();
            writableNativeMap.putInt("retcode", 0);
            writableNativeMap.putString("message", Mt.f.b);
            com.facebook.react.bridge.WritableNativeMap writableNativeMap2 = new com.facebook.react.bridge.WritableNativeMap();
            if (strDecodeString != null) {
                writableNativeMap2.putString("value", strDecodeString);
            } else {
                writableNativeMap2.putNull("value");
            }
            writableNativeMap.putMap("data", writableNativeMap2);
            promise.resolve(writableNativeMap);
        } catch (java.lang.Exception e) {
            at.f.a.b(TAG, "getStringAsync() 异常:" + e.getMessage());
            java.lang.String message = e.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            promise.reject("EXCEPTION", message, e);
        }
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboMmkvSpec
    public boolean removeKey(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "key");
        at.f fVar = at.f.a;
        fVar.a(TAG, "delete() 同步方法被调用: key=" + str);
        boolean z = false;
        try {
            if (str.length() == 0) {
                fVar.b(TAG, "delete() 错误: key 不能为空");
            } else {
                getMMKVInstance().removeValueForKey(str);
                fVar.a(TAG, "delete() 成功: key=" + str);
                z = true;
            }
        } catch (java.lang.Exception e) {
            at.f.a.b(TAG, "delete() 异常:" + e.getMessage());
        }
        return z;
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboMmkvSpec
    public boolean setBoolean(@D60.l java.lang.String str, boolean z) {
        kotlin.jvm.internal.K.p(str, "key");
        at.f fVar = at.f.a;
        fVar.a(TAG, "setBoolean() 同步方法被调用: key=" + str + ", value=" + z);
        boolean z2 = false;
        try {
            if (str.length() == 0) {
                fVar.b(TAG, "setBoolean() 错误: key 不能为空");
            } else {
                boolean zEncode = getMMKVInstance().encode(str, z);
                fVar.a(TAG, "setBoolean() 成功: key=" + str + ", result=" + zEncode);
                z2 = zEncode;
            }
        } catch (java.lang.Exception e) {
            at.f.a.b(TAG, "setBoolean() 异常:" + e.getMessage());
        }
        return z2;
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboMmkvSpec
    public boolean setNumber(@D60.l java.lang.String str, double d) {
        kotlin.jvm.internal.K.p(str, "key");
        at.f fVar = at.f.a;
        fVar.a(TAG, "setNumber() 同步方法被调用: key=" + str + ", value=" + d);
        boolean z = false;
        try {
            if (str.length() == 0) {
                fVar.b(TAG, "setNumber() 错误: key 不能为空");
            } else {
                boolean zEncode = getMMKVInstance().encode(str, d);
                fVar.a(TAG, "setNumber() 成功: key=" + str + ", result=" + zEncode);
                z = zEncode;
            }
        } catch (java.lang.Exception e) {
            at.f.a.b(TAG, "setNumber() 异常:" + e.getMessage());
        }
        return z;
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboMmkvSpec
    public boolean setString(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(str2, "value");
        at.f.a.a(TAG, "setString() 同步方法被调用: key=" + str);
        try {
            if (str.length() == 0) {
                return false;
            }
            return getMMKVInstance().encode(str, str2);
        } catch (java.lang.Exception e) {
            at.f.a.b(TAG, "setString() 异常:" + e.getMessage());
            return false;
        }
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboMmkvSpec
    public void setStringAsync(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l com.facebook.react.bridge.Promise promise) {
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(str2, "value");
        kotlin.jvm.internal.K.p(promise, "promise");
        at.f fVar = at.f.a;
        fVar.a(TAG, "setStringAsync() 异步方法被调用: key=" + str);
        try {
            if (str.length() == 0) {
                fVar.b(TAG, "setStringAsync() 错误: key 不能为空");
                promise.reject("INPUT_ERROR", "key 不能为空");
                return;
            }
            if (!getMMKVInstance().encode(str, str2)) {
                fVar.b(TAG, "setStringAsync() 失败: key=" + str);
                promise.reject("MMKV_ERROR", "MMKV 写入失败");
                return;
            }
            fVar.a(TAG, "setStringAsync() 成功: key=" + str);
            com.facebook.react.bridge.WritableNativeMap writableNativeMap = new com.facebook.react.bridge.WritableNativeMap();
            writableNativeMap.putInt("retcode", 0);
            writableNativeMap.putString("message", Mt.f.b);
            writableNativeMap.putNull("data");
            promise.resolve(writableNativeMap);
        } catch (java.lang.Exception e) {
            at.f.a.b(TAG, "setStringAsync() 异常:" + e.getMessage());
            java.lang.String message = e.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            promise.reject("EXCEPTION", message, e);
        }
    }
}
