package com.mihoyo.platform.oaidkit;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class OAIDInitializer {

    @D60.m
    private static android.os.Handler handler;
    private static volatile boolean isInit;

    @D60.m
    private static com.mihoyo.platform.oaidkit.interf.IOAIDInitListener mListener;

    @D60.m
    private static android.os.Messenger messenger;

    @D60.m
    private static android.content.ServiceConnection serviceConn;
    private static boolean serviceStop;

    @D60.l
    public static final com.mihoyo.platform.oaidkit.OAIDInitializer INSTANCE = new com.mihoyo.platform.oaidkit.OAIDInitializer();

    @D60.l
    private static java.lang.String oaid = "";

    @D60.l
    private static java.lang.String vaid = "";

    @D60.l
    private static java.lang.String aaid = "";

    private OAIDInitializer() {
    }

    @kz.n
    public static final void clear() {
        com.mihoyo.platform.oaidkit.util.SPUtil.INSTANCE.clear();
    }

    private final void fillingErrorId(int i) {
        oaid = "error_" + i;
        vaid = "error_" + i;
        aaid = "error_" + i;
    }

    @kz.n
    @D60.l
    public static final java.lang.String getAAID() {
        java.lang.String aaid2 = com.mihoyo.platform.oaidkit.util.SPUtil.INSTANCE.getAAID();
        return aaid2.length() == 0 ? aaid : aaid2;
    }

    @kz.n
    @D60.l
    public static final java.lang.String getOAID() {
        java.lang.String oaid2 = com.mihoyo.platform.oaidkit.util.SPUtil.INSTANCE.getOAID();
        return oaid2.length() == 0 ? oaid : oaid2;
    }

    @kz.n
    @D60.l
    public static final java.lang.String getVAID() {
        java.lang.String vaid2 = com.mihoyo.platform.oaidkit.util.SPUtil.INSTANCE.getVAID();
        return vaid2.length() == 0 ? vaid : vaid2;
    }

    private final void initCert(android.content.Context context, java.lang.String str) {
        try {
            java.lang.reflect.Method method = java.lang.Class.forName("com.bun.miitmdid.core.MdidSdkHelper").getMethod("InitCert", android.content.Context.class, java.lang.String.class);
            if (method != null) {
                if (str == null || JA.P.O3(str)) {
                    str = com.mihoyo.platform.oaidkit.util.FileUtil.readCert(context, context.getApplicationInfo().packageName + ".cert.pem");
                }
                method.invoke(null, context, str);
            }
        } catch (java.lang.Throwable th) {
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.w("init cert error", th);
            fillingErrorId(com.mihoyo.platform.oaidkit.OAIDErrorCode.ERROR_INIT_CER);
        }
    }

    @kz.n
    public static final synchronized void initOAID(@D60.l final android.content.Context context, @D60.m com.mihoyo.platform.oaidkit.interf.IOAIDInitListener iOAIDInitListener, @D60.m final java.lang.String str, @D60.m final java.lang.Boolean bool, @D60.m final java.lang.Boolean bool2, final long j) {
        kotlin.jvm.internal.K.p(context, "context");
        if (isInit) {
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.i("is already init.");
            if (iOAIDInitListener != null) {
                iOAIDInitListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_INIT_FINISH, "", "");
            }
        } else {
            isInit = true;
            com.mihoyo.platform.oaidkit.util.SPUtil.INSTANCE.init(context);
            mListener = iOAIDInitListener;
            new java.lang.Thread(new java.lang.Runnable() { // from class: com.mihoyo.platform.oaidkit.c
                @Override // java.lang.Runnable
                public final void run() {
                    com.mihoyo.platform.oaidkit.OAIDInitializer.m40initOAID$lambda1(bool, context, str, bool2, j);
                }
            }).start();
        }
    }

    public static /* synthetic */ void initOAID$default(android.content.Context context, com.mihoyo.platform.oaidkit.interf.IOAIDInitListener iOAIDInitListener, java.lang.String str, java.lang.Boolean bool, java.lang.Boolean bool2, long j, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        java.lang.String str2 = str;
        if ((i & 8) != 0) {
            bool = java.lang.Boolean.FALSE;
        }
        java.lang.Boolean bool3 = bool;
        if ((i & 16) != 0) {
            bool2 = java.lang.Boolean.TRUE;
        }
        initOAID(context, iOAIDInitListener, str2, bool3, bool2, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: initOAID$lambda-1, reason: not valid java name */
    public static final void m40initOAID$lambda1(java.lang.Boolean bool, android.content.Context context, java.lang.String str, java.lang.Boolean bool2, long j) {
        kotlin.jvm.internal.K.p(context, "$context");
        try {
            com.mihoyo.platform.oaidkit.interf.IOAIDInitListener iOAIDInitListener = mListener;
            if (iOAIDInitListener != null) {
                iOAIDInitListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.ON_INIT, "", "start init.");
            }
            if (android.os.Build.VERSION.SDK_INT < 29) {
                com.mihoyo.platform.oaidkit.interf.IOAIDInitListener iOAIDInitListener2 = mListener;
                if (iOAIDInitListener2 != null) {
                    iOAIDInitListener2.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.INIT_RESULT, com.mihoyo.platform.oaidkit.OAIDResult.fail.name(), "not support version.");
                }
                com.mihoyo.platform.oaidkit.interf.IOAIDInitListener iOAIDInitListener3 = mListener;
                if (iOAIDInitListener3 != null) {
                    iOAIDInitListener3.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_INIT_FINISH, "", "");
                }
                INSTANCE.fillingErrorId(com.mihoyo.platform.oaidkit.OAIDErrorCode.ERROR_OS_VERSION);
                return;
            }
            if (kotlin.jvm.internal.K.g(bool, java.lang.Boolean.TRUE)) {
                com.mihoyo.platform.oaidkit.OAIDInitializer oAIDInitializer = INSTANCE;
                android.content.Context applicationContext = context.getApplicationContext();
                kotlin.jvm.internal.K.o(applicationContext, "context.applicationContext");
                oAIDInitializer.initService(applicationContext, str, bool2 != null ? bool2.booleanValue() : true, j);
                return;
            }
            try {
                ce.e.f(new ce.e.d() { // from class: com.mihoyo.platform.oaidkit.a
                    public final void log(java.lang.String str2) {
                        com.mihoyo.platform.oaidkit.OAIDInitializer.m41initOAID$lambda1$lambda0(str2);
                    }
                }).f(context, "msaoaidsec");
            } catch (java.lang.Throwable th) {
                com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.w("load oaid so error", th);
                INSTANCE.fillingErrorId(com.mihoyo.platform.oaidkit.OAIDErrorCode.ERROR_LOAD_SO);
            }
            com.mihoyo.platform.oaidkit.OAIDInitializer oAIDInitializer2 = INSTANCE;
            oAIDInitializer2.initCert(context, str);
            oAIDInitializer2.initSDK(context);
        } catch (java.lang.Throwable th2) {
            com.mihoyo.platform.oaidkit.interf.IOAIDInitListener iOAIDInitListener4 = mListener;
            if (iOAIDInitListener4 != null) {
                com.mihoyo.platform.oaidkit.OAIDInitEvent oAIDInitEvent = com.mihoyo.platform.oaidkit.OAIDInitEvent.INIT_RESULT;
                java.lang.String strName = com.mihoyo.platform.oaidkit.OAIDResult.fail.name();
                java.lang.String message = th2.getMessage();
                if (message == null) {
                    message = "unknown error";
                }
                iOAIDInitListener4.onEvent(oAIDInitEvent, strName, message);
            }
            com.mihoyo.platform.oaidkit.interf.IOAIDInitListener iOAIDInitListener5 = mListener;
            if (iOAIDInitListener5 != null) {
                iOAIDInitListener5.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_INIT_FINISH, "", "");
            }
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.w("init oaid error", th2);
            INSTANCE.fillingErrorId(com.mihoyo.platform.oaidkit.OAIDErrorCode.ERROR_UNKNOWN);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: initOAID$lambda-1$lambda-0, reason: not valid java name */
    public static final void m41initOAID$lambda1$lambda0(java.lang.String str) {
        com.mihoyo.platform.oaidkit.util.LogUtil logUtil = com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE;
        kotlin.jvm.internal.K.o(str, "it");
        logUtil.i(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011d  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void initSDK(android.content.Context context) throws java.lang.ClassNotFoundException {
        java.lang.Class<?> cls;
        int i;
        java.lang.String str;
        java.lang.String strName;
        com.mihoyo.platform.oaidkit.interf.IOAIDInitListener iOAIDInitListener;
        com.mihoyo.platform.oaidkit.interf.IOAIDInitListener iOAIDInitListener2;
        int iIntValue;
        java.lang.Object objInvoke;
        final kotlin.jvm.internal.k0.f fVar = new kotlin.jvm.internal.k0.f();
        try {
            cls = java.lang.Class.forName("com.bun.miitmdid.core.MdidSdkHelper");
        } catch (java.lang.ClassNotFoundException e) {
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.w("MdidSdkHelper not found", e);
            cls = null;
        }
        if (com.bun.miitmdid.interfaces.IIdentifierListener.class == 0 || cls == null) {
            fillingErrorId(com.mihoyo.platform.oaidkit.OAIDErrorCode.ERROR_NO_CLASS_DEF);
            com.mihoyo.platform.oaidkit.interf.IOAIDInitListener iOAIDInitListener3 = mListener;
            if (iOAIDInitListener3 != null) {
                iOAIDInitListener3.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_INIT_FINISH, "", "");
                return;
            }
            return;
        }
        try {
            java.lang.reflect.Field declaredField = cls.getDeclaredField("SDK_VERSION_CODE");
            declaredField.setAccessible(true);
            i = declaredField.getInt(null);
        } catch (java.lang.Throwable unused) {
            i = 0;
        }
        com.mihoyo.platform.oaidkit.interf.IOAIDInitListener iOAIDInitListener4 = mListener;
        if (iOAIDInitListener4 != null) {
            iOAIDInitListener4.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.ON_GET_VERSION, "", java.lang.String.valueOf(i));
        }
        try {
            java.lang.Object objNewProxyInstance = java.lang.reflect.Proxy.newProxyInstance(com.bun.miitmdid.interfaces.IIdentifierListener.class.getClassLoader(), new java.lang.Class[]{com.bun.miitmdid.interfaces.IIdentifierListener.class}, new java.lang.reflect.InvocationHandler() { // from class: com.mihoyo.platform.oaidkit.b
                @Override // java.lang.reflect.InvocationHandler
                public final java.lang.Object invoke(java.lang.Object obj, java.lang.reflect.Method method, java.lang.Object[] objArr) {
                    return com.mihoyo.platform.oaidkit.OAIDInitializer.m42initSDK$lambda8(fVar, obj, method, objArr);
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
                    switch (fVar.a) {
                    }
                    com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.i(str);
                    int i2 = fVar.a;
                    if (i2 == 1008610) {
                    }
                    iOAIDInitListener = mListener;
                    if (iOAIDInitListener != null) {
                    }
                    if (kotlin.jvm.internal.K.g(strName, com.mihoyo.platform.oaidkit.OAIDResult.fail.name())) {
                        return;
                    } else {
                        return;
                    }
                }
            } catch (java.lang.Exception unused3) {
            }
        } catch (java.lang.Throwable th) {
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.w("init oaid sdk error", th);
            fillingErrorId(com.mihoyo.platform.oaidkit.OAIDErrorCode.ERROR_INIT_SDK);
            com.mihoyo.platform.oaidkit.interf.IOAIDInitListener iOAIDInitListener5 = mListener;
            if (iOAIDInitListener5 != null) {
                iOAIDInitListener5.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_INIT_FINISH, "", "");
            }
        }
        if (objInvoke == null) {
            throw new java.lang.NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        iIntValue = ((java.lang.Integer) objInvoke).intValue();
        fVar.a = iIntValue;
        switch (fVar.a) {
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
        com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.i(str);
        int i22 = fVar.a;
        strName = i22 == 1008610 ? i22 != 1008614 ? com.mihoyo.platform.oaidkit.OAIDResult.fail.name() : com.mihoyo.platform.oaidkit.OAIDResult.unknown.name() : com.mihoyo.platform.oaidkit.OAIDResult.success.name();
        iOAIDInitListener = mListener;
        if (iOAIDInitListener != null) {
            iOAIDInitListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.INIT_RESULT, strName, "init result: " + str);
        }
        if (kotlin.jvm.internal.K.g(strName, com.mihoyo.platform.oaidkit.OAIDResult.fail.name()) || (iOAIDInitListener2 = mListener) == null) {
            return;
        }
        iOAIDInitListener2.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_INIT_FINISH, "", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: initSDK$lambda-8, reason: not valid java name */
    public static final java.lang.Object m42initSDK$lambda8(kotlin.jvm.internal.k0.f fVar, java.lang.Object obj, java.lang.reflect.Method method, java.lang.Object[] objArr) {
        java.lang.Object objInvoke;
        kotlin.jvm.internal.K.p(fVar, "$i");
        try {
            boolean zBooleanValue = false;
            java.lang.Object obj2 = objArr.length < 2 ? objArr[0] : objArr[1];
            java.lang.Class<?> cls = obj2.getClass();
            if (objArr.length < 2) {
                java.lang.Object objInvoke2 = cls.getMethod("isSupported", null).invoke(obj2, null);
                java.lang.Boolean bool = objInvoke2 instanceof java.lang.Boolean ? (java.lang.Boolean) objInvoke2 : null;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                }
            } else {
                java.lang.Object obj3 = objArr[0];
                java.lang.Boolean bool2 = obj3 instanceof java.lang.Boolean ? (java.lang.Boolean) obj3 : null;
                if (bool2 != null) {
                    zBooleanValue = bool2.booleanValue();
                }
            }
            if (zBooleanValue) {
                com.mihoyo.platform.oaidkit.interf.IOAIDInitListener iOAIDInitListener = mListener;
                if (iOAIDInitListener != null) {
                    iOAIDInitListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.ON_GET_OAID, "", "get oaid.");
                }
                java.lang.Object objInvoke3 = cls.getMethod("getOAID", null).invoke(obj2, null);
                if (objInvoke3 == null) {
                    throw new java.lang.NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                java.lang.String str = (java.lang.String) objInvoke3;
                oaid = str;
                com.mihoyo.platform.oaidkit.OAIDInitializer oAIDInitializer = INSTANCE;
                oAIDInitializer.saveOAID(str);
                try {
                    objInvoke = cls.getMethod("getVAID", null).invoke(obj2, null);
                } catch (java.lang.Throwable unused) {
                }
                if (objInvoke == null) {
                    throw new java.lang.NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                java.lang.String str2 = (java.lang.String) objInvoke;
                vaid = str2;
                oAIDInitializer.saveVAID(str2);
                java.lang.Object objInvoke4 = cls.getMethod("getAAID", null).invoke(obj2, null);
                if (objInvoke4 == null) {
                    throw new java.lang.NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                java.lang.String str3 = (java.lang.String) objInvoke4;
                aaid = str3;
                oAIDInitializer.saveAAID(str3);
                com.mihoyo.platform.oaidkit.interf.IOAIDInitListener iOAIDInitListener2 = mListener;
                if (iOAIDInitListener2 != null) {
                    iOAIDInitListener2.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_RESULT, (com.mihoyo.platform.oaidkit.OAIDErrorCode.INSTANCE.usable(oaid) ? com.mihoyo.platform.oaidkit.OAIDResult.success : com.mihoyo.platform.oaidkit.OAIDResult.fail).name(), "oaid result: " + oaid);
                }
            } else {
                INSTANCE.fillingErrorId(com.mihoyo.platform.oaidkit.OAIDErrorCode.ERROR_NOT_SUPPORT);
            }
            com.mihoyo.platform.oaidkit.interf.IOAIDInitListener iOAIDInitListener3 = mListener;
            if (iOAIDInitListener3 != null) {
                iOAIDInitListener3.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_INIT_FINISH, "", "");
            }
        } catch (java.lang.Throwable th) {
            INSTANCE.fillingErrorId(fVar.a);
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.e("get oaid error", th);
            com.mihoyo.platform.oaidkit.interf.IOAIDInitListener iOAIDInitListener4 = mListener;
            if (iOAIDInitListener4 != null) {
                iOAIDInitListener4.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_INIT_FINISH, "", "");
            }
        }
        return null;
    }

    private final void initService(final android.content.Context context, final java.lang.String str, final boolean z, final long j) {
        if (str == null || JA.P.O3(str)) {
            try {
                str = com.mihoyo.platform.oaidkit.util.FileUtil.readCert(context, context.getApplicationInfo().packageName + ".cert.pem");
            } catch (java.lang.Throwable unused) {
                str = null;
            }
        }
        handler = new android.os.Handler(android.os.Looper.getMainLooper()) { // from class: com.mihoyo.platform.oaidkit.OAIDInitializer.initService.1
            @Override // android.os.Handler
            public void handleMessage(@D60.l android.os.Message message) {
                kotlin.jvm.internal.K.p(message, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                super.handleMessage(message);
                try {
                    int i = message.what;
                    java.lang.String str2 = "";
                    if (i != 102) {
                        if (i == 103) {
                            android.os.Bundle data = message.getData();
                            java.lang.String string = data.getString("event");
                            if (string == null) {
                                string = com.mihoyo.platform.oaidkit.OAIDInitEvent.ON_INIT.name();
                            }
                            kotlin.jvm.internal.K.o(string, "bundle.getString(OAIDLoa…AIDInitEvent.ON_INIT.name");
                            java.lang.String string2 = data.getString(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT);
                            if (string2 == null) {
                                string2 = "";
                            }
                            java.lang.String string3 = data.getString(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                            if (string3 != null) {
                                str2 = string3;
                            }
                            com.mihoyo.platform.oaidkit.interf.IOAIDInitListener iOAIDInitListener = com.mihoyo.platform.oaidkit.OAIDInitializer.mListener;
                            if (iOAIDInitListener != null) {
                                iOAIDInitListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.valueOf(string), string2, str2);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    android.os.Bundle data2 = message.getData();
                    com.mihoyo.platform.oaidkit.OAIDInitializer oAIDInitializer = com.mihoyo.platform.oaidkit.OAIDInitializer.INSTANCE;
                    java.lang.String string4 = data2.getString(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_OAID);
                    if (string4 == null) {
                        string4 = "";
                    }
                    com.mihoyo.platform.oaidkit.OAIDInitializer.oaid = string4;
                    oAIDInitializer.saveOAID(com.mihoyo.platform.oaidkit.OAIDInitializer.oaid);
                    com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.i("oaid-client receive oaid: " + com.mihoyo.platform.oaidkit.OAIDInitializer.oaid);
                    java.lang.String string5 = data2.getString(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_VAID);
                    if (string5 == null) {
                        string5 = "";
                    }
                    com.mihoyo.platform.oaidkit.OAIDInitializer.vaid = string5;
                    oAIDInitializer.saveVAID(com.mihoyo.platform.oaidkit.OAIDInitializer.vaid);
                    java.lang.String string6 = data2.getString(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_AAID);
                    if (string6 != null) {
                        str2 = string6;
                    }
                    com.mihoyo.platform.oaidkit.OAIDInitializer.aaid = str2;
                    oAIDInitializer.saveAAID(com.mihoyo.platform.oaidkit.OAIDInitializer.aaid);
                    oAIDInitializer.stopService(context, data2.getInt(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_PID));
                } catch (java.lang.Throwable th) {
                    th.printStackTrace();
                }
            }
        };
        messenger = new android.os.Messenger(handler);
        serviceConn = new android.content.ServiceConnection() { // from class: com.mihoyo.platform.oaidkit.OAIDInitializer.initService.2
            @Override // android.content.ServiceConnection
            public void onServiceConnected(@D60.m android.content.ComponentName componentName, @D60.m android.os.IBinder iBinder) {
                android.os.Messenger messenger2 = new android.os.Messenger(iBinder);
                android.os.Message messageObtain = android.os.Message.obtain();
                messageObtain.what = 101;
                android.os.Bundle bundle = new android.os.Bundle();
                bundle.putString(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_CERT, str);
                bundle.putBoolean(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_DIRECTLY_CALL, z);
                bundle.putLong(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_EXPIRE_TIME, j);
                messageObtain.setData(bundle);
                messageObtain.replyTo = com.mihoyo.platform.oaidkit.OAIDInitializer.messenger;
                try {
                    messenger2.send(messageObtain);
                } catch (java.lang.Throwable th) {
                    th.printStackTrace();
                }
                int iMyPid = android.os.Process.myPid();
                com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.i("oaid-client onServiceConnected, main process id: " + iMyPid);
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(@D60.m android.content.ComponentName componentName) {
                if (com.mihoyo.platform.oaidkit.OAIDInitializer.serviceStop) {
                    return;
                }
                com.mihoyo.platform.oaidkit.interf.IOAIDInitListener iOAIDInitListener = com.mihoyo.platform.oaidkit.OAIDInitializer.mListener;
                if (iOAIDInitListener != null) {
                    iOAIDInitListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.SERVICE_CONNECTION_ERROR, "", "service disconnected without stop");
                }
                com.mihoyo.platform.oaidkit.interf.IOAIDInitListener iOAIDInitListener2 = com.mihoyo.platform.oaidkit.OAIDInitializer.mListener;
                if (iOAIDInitListener2 != null) {
                    iOAIDInitListener2.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_INIT_FINISH, "", "");
                }
            }
        };
        try {
            android.content.Intent intent = new android.content.Intent(context, (java.lang.Class<?>) com.mihoyo.platform.oaidkit.OAIDLoadService.class);
            android.content.ServiceConnection serviceConnection = serviceConn;
            if (serviceConnection != null) {
                context.bindService(intent, serviceConnection, 1);
                serviceStop = false;
            }
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveAAID(java.lang.String str) {
        if (com.mihoyo.platform.oaidkit.OAIDErrorCode.INSTANCE.usable(str)) {
            com.mihoyo.platform.oaidkit.util.SPUtil.INSTANCE.saveAAID(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveOAID(java.lang.String str) {
        com.mihoyo.platform.oaidkit.interf.IOAIDInitListener iOAIDInitListener;
        com.mihoyo.platform.oaidkit.util.SPUtil sPUtil = com.mihoyo.platform.oaidkit.util.SPUtil.INSTANCE;
        java.lang.String oaid2 = sPUtil.getOAID();
        if (!kotlin.jvm.internal.K.g(str, oaid2) && (iOAIDInitListener = mListener) != null) {
            iOAIDInitListener.onEvent(com.mihoyo.platform.oaidkit.OAIDInitEvent.OAID_CHANGE, "", oaid2 + "->" + str);
        }
        if (com.mihoyo.platform.oaidkit.OAIDErrorCode.INSTANCE.usable(str)) {
            sPUtil.saveOAID(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveVAID(java.lang.String str) {
        if (com.mihoyo.platform.oaidkit.OAIDErrorCode.INSTANCE.usable(str)) {
            com.mihoyo.platform.oaidkit.util.SPUtil.INSTANCE.saveVAID(str);
        }
    }

    @kz.n
    public static final synchronized void setOAID(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_OAID);
        oaid = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopService(android.content.Context context, int i) {
        try {
            serviceStop = true;
            android.content.Intent intent = new android.content.Intent(context, (java.lang.Class<?>) com.mihoyo.platform.oaidkit.OAIDLoadService.class);
            android.content.ServiceConnection serviceConnection = serviceConn;
            if (serviceConnection != null) {
                context.unbindService(serviceConnection);
            }
            context.stopService(intent);
            android.os.Process.killProcess(i);
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0040, code lost:
    
        r0 = new java.lang.StringBuilder();
        r2 = r8.length();
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004a, code lost:
    
        if (r3 >= r2) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004c, code lost:
    
        r5 = r8.charAt(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        if (java.lang.Character.isDigit(r5) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0056, code lost:
    
        r0.append(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0059, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005c, code lost:
    
        r8 = r0.toString();
        kotlin.jvm.internal.K.o(r8, "filterTo(StringBuilder(), predicate).toString()");
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0069, code lost:
    
        if (r8.length() <= 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006b, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0070, code lost:
    
        if (r0 >= r8.length()) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
    
        if (r8.charAt(r0) != '0') goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007a, code lost:
    
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007d, code lost:
    
        return -2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int oaidInvalidCheck(@D60.l java.lang.String str) throws java.io.IOException {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_OAID);
        if (str.length() == 0) {
            return -1;
        }
        if (kotlin.jvm.internal.K.g(str, "error_1008010")) {
            return -2;
        }
        if (JA.K.J2(str, "error_", false, 2, (java.lang.Object) null)) {
            return -3;
        }
        int i = 0;
        while (true) {
            try {
                if (i >= str.length()) {
                    break;
                }
                char cCharAt = str.charAt(i);
                if (cCharAt != '-' && cCharAt != '_' && !java.lang.Character.isDigit(cCharAt)) {
                    break;
                }
                i++;
            } catch (java.lang.Exception unused) {
            }
        }
        return 0;
    }
}
