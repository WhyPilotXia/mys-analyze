package com.mihoyo.platform.oaidkit;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class OAIDLoadService extends android.app.Service {

    @D60.l
    public static final com.mihoyo.platform.oaidkit.OAIDLoadService.Companion Companion = new com.mihoyo.platform.oaidkit.OAIDLoadService.Companion(null);

    @D60.l
    public static final java.lang.String KEY_AAID = "aaid";

    @D60.l
    public static final java.lang.String KEY_CERT = "cert";

    @D60.l
    public static final java.lang.String KEY_DIRECTLY_CALL = "directly_call";

    @D60.l
    public static final java.lang.String KEY_EVENT = "event";

    @D60.l
    public static final java.lang.String KEY_EXPIRE_TIME = "expire_time";

    @D60.l
    public static final java.lang.String KEY_MSG = "msg";

    @D60.l
    public static final java.lang.String KEY_OAID = "oaid";

    @D60.l
    public static final java.lang.String KEY_PID = "pid";

    @D60.l
    public static final java.lang.String KEY_RESULT = "result";

    @D60.l
    public static final java.lang.String KEY_VAID = "vaid";
    public static final int MSG_EVENT = 103;
    public static final int MSG_REQUEST = 101;
    public static final int MSG_RESULT = 102;

    @D60.l
    private final com.mihoyo.platform.oaidkit.OAIDLoadService$eventListener$1 eventListener;

    @D60.l
    private final com.mihoyo.platform.oaidkit.OAIDLoadService$handler$1 handler;

    @D60.l
    private final android.os.Messenger messenger;

    @D60.m
    private android.os.Messenger replyTo;

    @D60.l
    private java.lang.String oaid = "";

    @D60.l
    private java.lang.String vaid = "";

    @D60.l
    private java.lang.String aaid = "";

    @D60.l
    private final java.util.concurrent.atomic.AtomicBoolean isOAIDInitFinish = new java.util.concurrent.atomic.AtomicBoolean(false);

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.os.Handler, com.mihoyo.platform.oaidkit.OAIDLoadService$handler$1] */
    public OAIDLoadService() {
        final android.os.Looper mainLooper = android.os.Looper.getMainLooper();
        ?? r1 = new android.os.Handler(mainLooper) { // from class: com.mihoyo.platform.oaidkit.OAIDLoadService$handler$1
            @Override // android.os.Handler
            public void handleMessage(@D60.l android.os.Message message) {
                kotlin.jvm.internal.K.p(message, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                super.handleMessage(message);
                android.os.Bundle data = message.getData();
                this.this$0.replyTo = message.replyTo;
                int iMyPid = android.os.Process.myPid();
                if (message.what == 101) {
                    java.lang.String string = data.getString(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_CERT);
                    if (string == null) {
                        string = "";
                    }
                    boolean z = data.getBoolean(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_DIRECTLY_CALL);
                    long j = data.getLong(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_EXPIRE_TIME);
                    com.mihoyo.platform.oaidkit.OAIDLoadService oAIDLoadService = this.this$0;
                    oAIDLoadService.loadMsaSDK(string, z, j, new com.mihoyo.platform.oaidkit.OAIDLoadService$handler$1$handleMessage$1(oAIDLoadService, iMyPid));
                }
            }
        };
        this.handler = r1;
        this.messenger = new android.os.Messenger((android.os.Handler) r1);
        this.eventListener = new com.mihoyo.platform.oaidkit.OAIDLoadService$eventListener$1(this);
    }

    private final void fillingErrorId(int i) {
        this.oaid = "error_" + i;
        this.vaid = "error_" + i;
        this.aaid = "error_" + i;
    }

    private final void getHuaweiOaidResult() {
        try {
            this.eventListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.ON_GET_OAID, "", "get oaid by hms");
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.i("get oaid by hms");
            java.lang.String string = android.provider.Settings.Global.getString(getApplicationContext().getContentResolver(), "pps_oaid");
            kotlin.jvm.internal.K.o(string, "getString(applicationCon…tentResolver, \"pps_oaid\")");
            this.oaid = string;
        } catch (java.lang.Throwable th) {
            fillingErrorId(com.mihoyo.platform.oaidkit.OAIDErrorCode.ERROR_DIRECTLY_CALL);
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.w("hms get oaid faild", th);
        }
    }

    private final void initCert(android.content.Context context, java.lang.String str) {
        try {
            java.lang.reflect.Method method = java.lang.Class.forName("com.bun.miitmdid.core.MdidSdkHelper").getMethod("InitCert", android.content.Context.class, java.lang.String.class);
            if (method != null) {
                method.invoke(null, context, str);
            }
        } catch (java.lang.Throwable th) {
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.w("init cert error", th);
            fillingErrorId(com.mihoyo.platform.oaidkit.OAIDErrorCode.ERROR_INIT_CER);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void initSDK(android.content.Context context, boolean z, final kotlin.jvm.functions.Function0<Ky.N0> function0) {
        java.lang.Class<?> cls;
        int i;
        int i2;
        java.lang.String str;
        java.lang.String strName;
        com.mihoyo.platform.oaidkit.OAIDResult oAIDResult;
        int iIntValue;
        java.lang.Object objInvoke;
        final kotlin.jvm.internal.k0.f fVar = new kotlin.jvm.internal.k0.f();
        try {
            cls = java.lang.Class.forName("com.bun.miitmdid.core.MdidSdkHelper");
        } catch (java.lang.Throwable th) {
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.w("MdidSdkHelper not found", th);
            cls = null;
        }
        if (com.bun.miitmdid.interfaces.IIdentifierListener.class == 0 || cls == null) {
            fillingErrorId(com.mihoyo.platform.oaidkit.OAIDErrorCode.ERROR_NO_CLASS_DEF);
            this.eventListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_INIT_FINISH, "", "");
            function0.invoke();
            return;
        }
        try {
            java.lang.reflect.Field declaredField = cls.getDeclaredField("SDK_VERSION_CODE");
            declaredField.setAccessible(true);
            i = declaredField.getInt(null);
        } catch (java.lang.Throwable unused) {
            i = 0;
        }
        this.eventListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.ON_GET_VERSION, "", java.lang.String.valueOf(i));
        final java.lang.String lowerCase = com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getDeviceManufacturer().toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.K.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if (z && kotlin.jvm.internal.K.g(lowerCase, "honor")) {
            this.eventListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.ON_GET_OAID, "", "get oaid by honor");
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.i("get oaid by honor");
            new java.lang.Thread(new java.lang.Runnable() { // from class: com.mihoyo.platform.oaidkit.h
                @Override // java.lang.Runnable
                public final void run() {
                    com.mihoyo.platform.oaidkit.OAIDLoadService.m43initSDK$lambda4(this.a, function0);
                }
            }).start();
            return;
        }
        com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.i(lowerCase + " get oaid by msa, version: " + i);
        try {
            java.lang.Object objNewProxyInstance = java.lang.reflect.Proxy.newProxyInstance(com.bun.miitmdid.interfaces.IIdentifierListener.class.getClassLoader(), new java.lang.Class[]{com.bun.miitmdid.interfaces.IIdentifierListener.class}, new java.lang.reflect.InvocationHandler() { // from class: com.mihoyo.platform.oaidkit.i
                @Override // java.lang.reflect.InvocationHandler
                public final java.lang.Object invoke(java.lang.Object obj, java.lang.reflect.Method method, java.lang.Object[] objArr) {
                    return com.mihoyo.platform.oaidkit.OAIDLoadService.m45initSDK$lambda5(this.a, lowerCase, function0, fVar, obj, method, objArr);
                }
            });
            try {
                try {
                    objInvoke = cls.getMethod("InitSdk", android.content.Context.class, java.lang.Boolean.TYPE, com.bun.miitmdid.interfaces.IIdentifierListener.class).invoke(null, context, java.lang.Boolean.TRUE, objNewProxyInstance);
                } catch (java.lang.Exception unused2) {
                    java.lang.Class cls2 = java.lang.Boolean.TYPE;
                    java.lang.reflect.Method method = cls.getMethod("InitSdk", android.content.Context.class, cls2, cls2, cls2, cls2, com.bun.miitmdid.interfaces.IIdentifierListener.class);
                    java.lang.Boolean bool = java.lang.Boolean.TRUE;
                    java.lang.Object objInvoke2 = method.invoke(null, context, bool, bool, bool, bool, objNewProxyInstance);
                    if (objInvoke2 == null) {
                        throw new java.lang.NullPointerException("null cannot be cast to non-null type kotlin.Int");
                    }
                    iIntValue = ((java.lang.Integer) objInvoke2).intValue();
                    fVar.a = iIntValue;
                    i2 = fVar.a;
                    switch (i2) {
                    }
                    if (i2 == 1008610) {
                    }
                    this.eventListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.INIT_RESULT, strName, "init result: " + str);
                    oAIDResult = com.mihoyo.platform.oaidkit.OAIDResult.fail;
                    if (kotlin.jvm.internal.K.g(strName, oAIDResult.name())) {
                    }
                }
            } catch (java.lang.Exception unused3) {
            }
        } catch (java.lang.Throwable th2) {
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.w("init oaid sdk error", th2);
            fillingErrorId(com.mihoyo.platform.oaidkit.OAIDErrorCode.ERROR_INIT_SDK);
            this.eventListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_INIT_FINISH, "", "");
            function0.invoke();
        }
        if (objInvoke == null) {
            throw new java.lang.NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        iIntValue = ((java.lang.Integer) objInvoke).intValue();
        fVar.a = iIntValue;
        i2 = fVar.a;
        switch (i2) {
            case 1008610:
                str = "成功";
                break;
            case 1008611:
                str = "不支持的厂商";
                break;
            case 1008612:
                str = "不支持设备";
                break;
            case 1008613:
                str = "加载配置文件出错";
                break;
            case 1008614:
                str = "回调中";
                break;
            case 1008615:
                str = "反射出错";
                break;
            case 1008616:
                str = "oaid证书异常";
                break;
            default:
                str = "其他原因";
                break;
        }
        strName = i2 == 1008610 ? i2 != 1008614 ? com.mihoyo.platform.oaidkit.OAIDResult.fail.name() : com.mihoyo.platform.oaidkit.OAIDResult.unknown.name() : com.mihoyo.platform.oaidkit.OAIDResult.success.name();
        this.eventListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.INIT_RESULT, strName, "init result: " + str);
        oAIDResult = com.mihoyo.platform.oaidkit.OAIDResult.fail;
        if (kotlin.jvm.internal.K.g(strName, oAIDResult.name())) {
            return;
        }
        if (kotlin.jvm.internal.K.g(lowerCase, "huawei")) {
            getHuaweiOaidResult();
            com.mihoyo.platform.oaidkit.OAIDLoadService$eventListener$1 oAIDLoadService$eventListener$1 = this.eventListener;
            com.mihoyo.platform.oaidkit.OAIDInitEvent oAIDInitEvent = com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_RESULT;
            if (com.mihoyo.platform.oaidkit.OAIDErrorCode.INSTANCE.usable(this.oaid)) {
                oAIDResult = com.mihoyo.platform.oaidkit.OAIDResult.success;
            }
            oAIDLoadService$eventListener$1.onEvent(oAIDInitEvent, oAIDResult.name(), this.oaid);
        }
        this.eventListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_INIT_FINISH, "", "");
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: initSDK$lambda-4, reason: not valid java name */
    public static final void m43initSDK$lambda4(final com.mihoyo.platform.oaidkit.OAIDLoadService oAIDLoadService, final kotlin.jvm.functions.Function0 function0) {
        android.os.Handler handler;
        java.lang.Runnable runnable;
        kotlin.jvm.internal.K.p(oAIDLoadService, "this$0");
        kotlin.jvm.internal.K.p(function0, "$resultAction");
        try {
            com.hihonor.ads.identifier.AdvertisingIdClient.Info advertisingIdInfo = com.hihonor.ads.identifier.AdvertisingIdClient.getAdvertisingIdInfo(oAIDLoadService.getApplicationContext());
            if (advertisingIdInfo != null) {
                java.lang.String str = advertisingIdInfo.id;
                kotlin.jvm.internal.K.o(str, "info.id");
                oAIDLoadService.oaid = str;
                if (advertisingIdInfo.isLimit) {
                    com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.i("honor get oaid limit");
                    oAIDLoadService.fillingErrorId(com.mihoyo.platform.oaidkit.OAIDErrorCode.ERROR_LIMIT);
                }
            }
            handler = new android.os.Handler(android.os.Looper.getMainLooper());
            runnable = new java.lang.Runnable() { // from class: com.mihoyo.platform.oaidkit.f
                @Override // java.lang.Runnable
                public final void run() {
                    com.mihoyo.platform.oaidkit.OAIDLoadService.m44initSDK$lambda4$lambda3(this.a, function0);
                }
            };
        } catch (java.lang.Throwable th) {
            try {
                oAIDLoadService.fillingErrorId(com.mihoyo.platform.oaidkit.OAIDErrorCode.ERROR_DIRECTLY_CALL);
                com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.w("honer get oaid faild", th);
                handler = new android.os.Handler(android.os.Looper.getMainLooper());
                runnable = new java.lang.Runnable() { // from class: com.mihoyo.platform.oaidkit.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.mihoyo.platform.oaidkit.OAIDLoadService.m44initSDK$lambda4$lambda3(this.a, function0);
                    }
                };
            } catch (java.lang.Throwable th2) {
                new android.os.Handler(android.os.Looper.getMainLooper()).post(new java.lang.Runnable() { // from class: com.mihoyo.platform.oaidkit.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.mihoyo.platform.oaidkit.OAIDLoadService.m44initSDK$lambda4$lambda3(this.a, function0);
                    }
                });
                throw th2;
            }
        }
        handler.post(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: initSDK$lambda-4$lambda-3, reason: not valid java name */
    public static final void m44initSDK$lambda4$lambda3(com.mihoyo.platform.oaidkit.OAIDLoadService oAIDLoadService, kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.internal.K.p(oAIDLoadService, "this$0");
        kotlin.jvm.internal.K.p(function0, "$resultAction");
        oAIDLoadService.eventListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_RESULT, (com.mihoyo.platform.oaidkit.OAIDErrorCode.INSTANCE.usable(oAIDLoadService.oaid) ? com.mihoyo.platform.oaidkit.OAIDResult.success : com.mihoyo.platform.oaidkit.OAIDResult.fail).name(), oAIDLoadService.oaid);
        oAIDLoadService.eventListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_INIT_FINISH, "", "");
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0059 A[Catch: all -> 0x001f, TRY_LEAVE, TryCatch #1 {all -> 0x001f, blocks: (B:3:0x0017, B:5:0x001c, B:9:0x0025, B:11:0x002c, B:13:0x003a, B:16:0x0040, B:25:0x0059, B:28:0x0070, B:44:0x00bb, B:45:0x00d7, B:47:0x00e1, B:49:0x00e9, B:50:0x00ec, B:52:0x00fa, B:53:0x00fc, B:55:0x0104, B:59:0x0116, B:54:0x0101, B:56:0x010a, B:57:0x010f, B:58:0x0110, B:18:0x0047, B:20:0x004d, B:23:0x0053, B:8:0x0022), top: B:65:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0110 A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:3:0x0017, B:5:0x001c, B:9:0x0025, B:11:0x002c, B:13:0x003a, B:16:0x0040, B:25:0x0059, B:28:0x0070, B:44:0x00bb, B:45:0x00d7, B:47:0x00e1, B:49:0x00e9, B:50:0x00ec, B:52:0x00fa, B:53:0x00fc, B:55:0x0104, B:59:0x0116, B:54:0x0101, B:56:0x010a, B:57:0x010f, B:58:0x0110, B:18:0x0047, B:20:0x004d, B:23:0x0053, B:8:0x0022), top: B:65:0x0017 }] */
    /* renamed from: initSDK$lambda-5, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final java.lang.Object m45initSDK$lambda5(com.mihoyo.platform.oaidkit.OAIDLoadService oAIDLoadService, java.lang.String str, kotlin.jvm.functions.Function0 function0, kotlin.jvm.internal.k0.f fVar, java.lang.Object obj, java.lang.reflect.Method method, java.lang.Object[] objArr) {
        boolean zBooleanValue;
        java.lang.Object objInvoke;
        kotlin.jvm.internal.K.p(oAIDLoadService, "this$0");
        kotlin.jvm.internal.K.p(str, "$manufacturer");
        kotlin.jvm.internal.K.p(function0, "$resultAction");
        kotlin.jvm.internal.K.p(fVar, "$i");
        try {
            boolean zBooleanValue2 = false;
            java.lang.Object obj2 = objArr.length < 2 ? objArr[0] : objArr[1];
            java.lang.Class<?> cls = obj2.getClass();
            if (objArr.length < 2) {
                java.lang.Object objInvoke2 = cls.getMethod("isSupported", null).invoke(obj2, null);
                java.lang.Boolean bool = objInvoke2 instanceof java.lang.Boolean ? (java.lang.Boolean) objInvoke2 : null;
                zBooleanValue = bool != null ? bool.booleanValue() : false;
                if (zBooleanValue) {
                    oAIDLoadService.fillingErrorId(com.mihoyo.platform.oaidkit.OAIDErrorCode.ERROR_NOT_SUPPORT);
                } else {
                    oAIDLoadService.eventListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.ON_GET_OAID, "", "get oaid by msa");
                    java.lang.Object objInvoke3 = cls.getMethod("getOAID", null).invoke(obj2, null);
                    if (objInvoke3 == null) {
                        throw new java.lang.NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    oAIDLoadService.oaid = (java.lang.String) objInvoke3;
                    try {
                        objInvoke = cls.getMethod("getVAID", null).invoke(obj2, null);
                    } catch (java.lang.Throwable unused) {
                    }
                    if (objInvoke == null) {
                        throw new java.lang.NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    oAIDLoadService.vaid = (java.lang.String) objInvoke;
                    java.lang.Object objInvoke4 = cls.getMethod("getAAID", null).invoke(obj2, null);
                    if (objInvoke4 == null) {
                        throw new java.lang.NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    oAIDLoadService.aaid = (java.lang.String) objInvoke4;
                    java.lang.Object objInvoke5 = cls.getMethod("isLimited", null).invoke(obj2, null);
                    java.lang.Boolean bool2 = objInvoke5 instanceof java.lang.Boolean ? (java.lang.Boolean) objInvoke5 : null;
                    if (bool2 != null) {
                        zBooleanValue2 = bool2.booleanValue();
                    }
                    if (zBooleanValue2) {
                        com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.i(str + " get oaid limit");
                        oAIDLoadService.fillingErrorId(com.mihoyo.platform.oaidkit.OAIDErrorCode.ERROR_LIMIT);
                    }
                    if (com.mihoyo.platform.oaidkit.OAIDInitializer.INSTANCE.oaidInvalidCheck(oAIDLoadService.oaid) < 0 && kotlin.jvm.internal.K.g(str, "huawei")) {
                        oAIDLoadService.getHuaweiOaidResult();
                    }
                    oAIDLoadService.eventListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_RESULT, (com.mihoyo.platform.oaidkit.OAIDErrorCode.INSTANCE.usable(oAIDLoadService.oaid) ? com.mihoyo.platform.oaidkit.OAIDResult.success : com.mihoyo.platform.oaidkit.OAIDResult.fail).name(), oAIDLoadService.oaid);
                }
                oAIDLoadService.eventListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_INIT_FINISH, "", "");
                function0.invoke();
            } else {
                java.lang.Object obj3 = objArr[0];
                java.lang.Boolean bool3 = obj3 instanceof java.lang.Boolean ? (java.lang.Boolean) obj3 : null;
                if (bool3 != null) {
                    zBooleanValue = bool3.booleanValue();
                }
                if (zBooleanValue) {
                }
                oAIDLoadService.eventListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_INIT_FINISH, "", "");
                function0.invoke();
            }
        } catch (java.lang.Throwable th) {
            oAIDLoadService.fillingErrorId(fVar.a);
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.w("oaid-service get oaid error", th);
            oAIDLoadService.eventListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_INIT_FINISH, "", "");
            function0.invoke();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadMsaSDK(java.lang.String str, boolean z, long j, final kotlin.jvm.functions.Function0<Ky.N0> function0) {
        this.isOAIDInitFinish.set(false);
        com.mihoyo.platform.oaidkit.OAIDLoadService$loadMsaSDK$syncAction$1 oAIDLoadService$loadMsaSDK$syncAction$1 = new com.mihoyo.platform.oaidkit.OAIDLoadService$loadMsaSDK$syncAction$1(this, function0);
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new java.lang.Runnable() { // from class: com.mihoyo.platform.oaidkit.d
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.oaidkit.OAIDLoadService.m46loadMsaSDK$lambda0(this.a, function0);
            }
        }, j);
        try {
            ce.e.f(new ce.e.d() { // from class: com.mihoyo.platform.oaidkit.e
                public final void log(java.lang.String str2) {
                    com.mihoyo.platform.oaidkit.OAIDLoadService.m47loadMsaSDK$lambda1(str2);
                }
            }).f(getApplicationContext(), "msaoaidsec");
        } catch (java.lang.Throwable th) {
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.w("load oaid so error", th);
            fillingErrorId(com.mihoyo.platform.oaidkit.OAIDErrorCode.ERROR_LOAD_SO);
        }
        android.content.Context applicationContext = getApplicationContext();
        kotlin.jvm.internal.K.o(applicationContext, "applicationContext");
        initCert(applicationContext, str);
        android.content.Context applicationContext2 = getApplicationContext();
        kotlin.jvm.internal.K.o(applicationContext2, "applicationContext");
        initSDK(applicationContext2, z, oAIDLoadService$loadMsaSDK$syncAction$1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadMsaSDK$lambda-0, reason: not valid java name */
    public static final void m46loadMsaSDK$lambda0(com.mihoyo.platform.oaidkit.OAIDLoadService oAIDLoadService, kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.internal.K.p(oAIDLoadService, "this$0");
        kotlin.jvm.internal.K.p(function0, "$resultAction");
        if (oAIDLoadService.isOAIDInitFinish.compareAndSet(false, true)) {
            oAIDLoadService.fillingErrorId(com.mihoyo.platform.oaidkit.OAIDErrorCode.ERROR_TIMEOUT);
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.i("oaid-service load msa sdk finish after timeout");
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadMsaSDK$lambda-1, reason: not valid java name */
    public static final void m47loadMsaSDK$lambda1(java.lang.String str) {
        com.mihoyo.platform.oaidkit.util.LogUtil logUtil = com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE;
        kotlin.jvm.internal.K.o(str, "it");
        logUtil.i(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onBind$lambda-6, reason: not valid java name */
    public static final void m48onBind$lambda6(com.mihoyo.platform.oaidkit.OAIDLoadService oAIDLoadService, java.lang.Thread.UncaughtExceptionHandler uncaughtExceptionHandler, java.lang.Thread thread, java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(oAIDLoadService, "this$0");
        com.mihoyo.platform.oaidkit.OAIDLoadService$eventListener$1 oAIDLoadService$eventListener$1 = oAIDLoadService.eventListener;
        com.mihoyo.platform.oaidkit.OAIDInitEvent oAIDInitEvent = com.mihoyo.platform.oaidkit.OAIDInitEvent.ON_UNCAUGHT_EXCEPTION;
        kotlin.jvm.internal.K.o(th, "e");
        oAIDLoadService$eventListener$1.onEvent(oAIDInitEvent, "", Ky.q.i(th));
        oAIDLoadService.eventListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_INIT_FINISH, "", "");
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    @Override // android.app.Service
    @D60.l
    public android.os.IBinder onBind(@D60.l android.content.Intent intent) {
        kotlin.jvm.internal.K.p(intent, "intent");
        final java.lang.Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = java.lang.Thread.getDefaultUncaughtExceptionHandler();
        java.lang.Thread.setDefaultUncaughtExceptionHandler(new java.lang.Thread.UncaughtExceptionHandler() { // from class: com.mihoyo.platform.oaidkit.g
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(java.lang.Thread thread, java.lang.Throwable th) {
                com.mihoyo.platform.oaidkit.OAIDLoadService.m48onBind$lambda6(this.a, defaultUncaughtExceptionHandler, thread, th);
            }
        });
        android.os.IBinder binder = this.messenger.getBinder();
        kotlin.jvm.internal.K.o(binder, "messenger.binder");
        return binder;
    }
}
