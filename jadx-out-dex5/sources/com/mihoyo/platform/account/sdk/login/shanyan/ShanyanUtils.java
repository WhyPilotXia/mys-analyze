package com.mihoyo.platform.account.sdk.login.shanyan;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ShanyanUtils {
    private static final int ERR_CODE_GET_PHONE = -2;
    private static final int ERR_CODE_GET_TOKEN = -3;
    private static final int ERR_CODE_INIT = -1;
    public static final int LOCAL_PHONE_DEFAULT_TIMEOUT = 4;
    private static final int SHANYAN_AUTH_CODE_SUCCEED = 1000;
    private static final int SHANYAN_GETPGONE_CODE_SUCCEED = 1022;
    private static final int SHANYAN_INIT_CODE_SUCCEED = 1022;

    @D60.l
    private static final java.lang.String module = "shanyan";

    @D60.m
    private static com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo oneKeyLoginInfo;

    @D60.l
    public static final com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils INSTANCE = new com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils();

    @D60.l
    private static com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.OneKeyStage mOneKeyStage = com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.OneKeyStage.UN_INIT;

    public enum OneKeyStage {
        UN_INIT,
        INIT_FAILED,
        INIT_SUCCEED,
        GET_PHONE_FAILED,
        GET_PHONE_SUCCEED,
        GET_TOKEN_FAILED,
        GET_TOKEN_SUCCEED
    }

    private ShanyanUtils() {
    }

    private final java.lang.String getOperatorType() {
        if (mOneKeyStage.compareTo(com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.OneKeyStage.INIT_SUCCEED) >= 0) {
            com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
            if (porteInfo.getApplicationContext() != null) {
                java.lang.String operatorType = com.chuanglan.shanyan_sdk.OneKeyLoginManager.getInstance().getOperatorType(porteInfo.getApplicationContext());
                kotlin.jvm.internal.K.o(operatorType, "getInstance().getOperato…eInfo.applicationContext)");
                return operatorType;
            }
        }
        com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("shanyan not init succeed!");
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getPhoneInfo(final com.mihoyo.platform.account.sdk.callback.IOneKeyLoginGetPhoneCallback iOneKeyLoginGetPhoneCallback) {
        java.lang.String operatorType;
        com.chuanglan.shanyan_sdk.OneKeyLoginManager oneKeyLoginManager;
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo;
        try {
            oneKeyLoginManager = com.chuanglan.shanyan_sdk.OneKeyLoginManager.getInstance();
            porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(e.getMessage());
            operatorType = "";
        }
        if (oneKeyLoginManager.currentSimCounts(porteInfo.getApplicationContext()) <= 0) {
            mOneKeyStage = com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.OneKeyStage.GET_PHONE_FAILED;
            oneKeyLoginInfo = null;
            if (iOneKeyLoginGetPhoneCallback != null) {
                iOneKeyLoginGetPhoneCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.ONEKEY_LOGIN_GET_PHONE_ERROR, "get phone info failed, sim count is 0");
            }
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(module, "get_phone", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", "check"), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, "get phone info failed, sim count is 0")}));
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportPreGetPhoneFailed("get phone info failed, sim count is 0");
            return;
        }
        operatorType = com.chuanglan.shanyan_sdk.OneKeyLoginManager.getInstance().getOperatorType(porteInfo.getApplicationContext());
        kotlin.jvm.internal.K.o(operatorType, "getInstance().getOperato…eInfo.applicationContext)");
        try {
            com.chuanglan.shanyan_sdk.OneKeyLoginManager.getInstance().clearScripCache(com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext());
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.i("shanyan clearScripCache");
        } catch (java.lang.Exception e2) {
            e2.printStackTrace();
        }
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(module, "get_phone", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", "call"), Ky.r0.a("operator", operatorType)}));
        com.chuanglan.shanyan_sdk.OneKeyLoginManager.getInstance().getPhoneInfo(new com.chuanglan.shanyan_sdk.listener.GetPhoneInfoListener() { // from class: com.mihoyo.platform.account.sdk.login.shanyan.a
            public final void getPhoneInfoStatus(int i, java.lang.String str) {
                com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.getPhoneInfo$lambda$5(iOneKeyLoginGetPhoneCallback, i, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPhoneInfo$lambda$5(com.mihoyo.platform.account.sdk.callback.IOneKeyLoginGetPhoneCallback iOneKeyLoginGetPhoneCallback, int i, java.lang.String str) {
        if (i == 1022) {
            try {
                org.json.JSONObject jSONObject = new org.json.JSONObject(str);
                com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo oneKeyLoginInfo2 = new com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo(jSONObject.optString("number"), jSONObject.optString("telecom"), jSONObject.optString("protocolName"), jSONObject.optString("protocolUrl"), INSTANCE.getOperatorType());
                mOneKeyStage = com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.OneKeyStage.GET_PHONE_SUCCEED;
                oneKeyLoginInfo = oneKeyLoginInfo2;
                if (iOneKeyLoginGetPhoneCallback != null) {
                    iOneKeyLoginGetPhoneCallback.onSuccess(oneKeyLoginInfo2);
                }
            } catch (java.lang.Exception e) {
                com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(e.getMessage());
                com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm(module, (16 & 2) != 0 ? null : "get_phone", -2, "phone info invalied", (16 & 16) != 0 ? null : null);
                com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportPreGetPhoneFailed("phone info invalied");
                if (iOneKeyLoginGetPhoneCallback != null) {
                    iOneKeyLoginGetPhoneCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.ONEKEY_LOGIN_GET_PHONE_ERROR, "phone info invalied");
                }
            }
        } else {
            mOneKeyStage = com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.OneKeyStage.GET_PHONE_FAILED;
            oneKeyLoginInfo = null;
            java.lang.String str2 = "get phone info failed: " + i + ' ' + str;
            if (iOneKeyLoginGetPhoneCallback != null) {
                iOneKeyLoginGetPhoneCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.ONEKEY_LOGIN_GET_PHONE_ERROR, str2);
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportPreGetPhoneFailed(str2);
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm(module, "get_phone", -2, "get phone response failed", Ny.o0.M(new Ky.V[]{Ky.r0.a(Mt.a.e, java.lang.Integer.valueOf(i)), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, str)}));
        }
        boolean scripCache = com.chuanglan.shanyan_sdk.OneKeyLoginManager.getInstance().getScripCache(com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext());
        com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.i("get phone info result: " + i + ' ' + str + ", scripCache: " + scripCache);
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(module, "get_phone", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT), Ky.r0.a(Mt.a.e, java.lang.Integer.valueOf(i)), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, str), Ky.r0.a("scrip_cache", java.lang.Boolean.valueOf(scripCache))}));
    }

    private final boolean getPreIntStatus() {
        if (mOneKeyStage.compareTo(com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.OneKeyStage.INIT_SUCCEED) >= 0) {
            return com.chuanglan.shanyan_sdk.OneKeyLoginManager.getInstance().getPreIntStatus();
        }
        com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("shanyan not init succeed!");
        return false;
    }

    public static /* synthetic */ void init$passport_sdk_release$default(com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils shanyanUtils, com.mihoyo.platform.account.sdk.callback.IOneKeyLoginGetPhoneCallback iOneKeyLoginGetPhoneCallback, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = 4;
        }
        shanyanUtils.init$passport_sdk_release(iOneKeyLoginGetPhoneCallback, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initAndGetPhone(final java.lang.String str, final com.mihoyo.platform.account.sdk.callback.IOneKeyLoginGetPhoneCallback iOneKeyLoginGetPhoneCallback) {
        new java.lang.Thread(new java.lang.Runnable() { // from class: com.mihoyo.platform.account.sdk.login.shanyan.d
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.initAndGetPhone$lambda$4(str, iOneKeyLoginGetPhoneCallback);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAndGetPhone$lambda$4(java.lang.String str, final com.mihoyo.platform.account.sdk.callback.IOneKeyLoginGetPhoneCallback iOneKeyLoginGetPhoneCallback) {
        kotlin.jvm.internal.K.p(str, "$appId");
        final kotlin.jvm.internal.k0.f fVar = new kotlin.jvm.internal.k0.f();
        final kotlin.jvm.internal.k0.h hVar = new kotlin.jvm.internal.k0.h();
        hVar.a = "";
        try {
            final java.util.concurrent.locks.ReentrantLock reentrantLock = new java.util.concurrent.locks.ReentrantLock();
            final java.util.concurrent.locks.Condition conditionNewCondition = reentrantLock.newCondition();
            com.chuanglan.shanyan_sdk.OneKeyLoginManager.getInstance().ipv6Enable(true);
            com.chuanglan.shanyan_sdk.OneKeyLoginManager.getInstance().init(com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext(), str, new com.chuanglan.shanyan_sdk.listener.InitListener() { // from class: com.mihoyo.platform.account.sdk.login.shanyan.b
                public final void getInitStatus(int i, java.lang.String str2) {
                    com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.initAndGetPhone$lambda$4$lambda$1(fVar, hVar, reentrantLock, conditionNewCondition, i, str2);
                }
            });
            reentrantLock.lock();
            try {
                conditionNewCondition.await(3L, java.util.concurrent.TimeUnit.SECONDS);
                reentrantLock.unlock();
            } catch (java.lang.Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } catch (java.lang.Throwable th2) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(th2));
        }
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new java.lang.Runnable() { // from class: com.mihoyo.platform.account.sdk.login.shanyan.c
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.initAndGetPhone$lambda$4$lambda$3(iOneKeyLoginGetPhoneCallback, fVar, hVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAndGetPhone$lambda$4$lambda$1(kotlin.jvm.internal.k0.f fVar, kotlin.jvm.internal.k0.h hVar, java.util.concurrent.locks.ReentrantLock reentrantLock, java.util.concurrent.locks.Condition condition, int i, java.lang.String str) {
        kotlin.jvm.internal.K.p(fVar, "$retCode");
        kotlin.jvm.internal.K.p(hVar, "$retMsg");
        kotlin.jvm.internal.K.p(reentrantLock, "$lock");
        if (i == 1022) {
            mOneKeyStage = com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.OneKeyStage.INIT_SUCCEED;
        } else {
            mOneKeyStage = com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.OneKeyStage.INIT_FAILED;
            fVar.a = i;
            kotlin.jvm.internal.K.o(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT);
            hVar.a = str;
        }
        reentrantLock.lock();
        try {
            condition.signal();
            Ky.N0 n0 = Ky.N0.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAndGetPhone$lambda$4$lambda$3(com.mihoyo.platform.account.sdk.callback.IOneKeyLoginGetPhoneCallback iOneKeyLoginGetPhoneCallback, kotlin.jvm.internal.k0.f fVar, kotlin.jvm.internal.k0.h hVar) {
        kotlin.jvm.internal.K.p(fVar, "$retCode");
        kotlin.jvm.internal.K.p(hVar, "$retMsg");
        if (mOneKeyStage.compareTo(com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.OneKeyStage.INIT_SUCCEED) >= 0) {
            INSTANCE.getPhoneInfo(iOneKeyLoginGetPhoneCallback);
            return;
        }
        if (iOneKeyLoginGetPhoneCallback != null) {
            iOneKeyLoginGetPhoneCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.ONEKEY_LOGIN_INIT_ERROR, "code: " + fVar.a + ", msg: " + ((java.lang.String) hVar.a));
        }
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm(module, "init", -1, "init failed", Ny.o0.M(new Ky.V[]{Ky.r0.a(Mt.a.e, java.lang.Integer.valueOf(fVar.a)), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, hVar.a)}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isDowngradeOperator(java.lang.String str) {
        com.mihoyo.platform.account.sdk.config.PorteBoxConfig porteBoxConfigObtain;
        java.util.List<java.lang.String> disabledOperators;
        return (str == null || str.length() == 0 || (porteBoxConfigObtain = com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager.INSTANCE.obtain()) == null || (disabledOperators = porteBoxConfigObtain.getDisabledOperators()) == null || !disabledOperators.contains(str)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loginAuth$lambda$7(final com.mihoyo.platform.account.sdk.callback.IOneKeyLoginAuthCallback iOneKeyLoginAuthCallback, final int i, final java.lang.String str) {
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new java.lang.Runnable() { // from class: com.mihoyo.platform.account.sdk.login.shanyan.f
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.loginAuth$lambda$7$lambda$6(i, str, iOneKeyLoginAuthCallback);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loginAuth$lambda$7$lambda$6(int i, java.lang.String str, com.mihoyo.platform.account.sdk.callback.IOneKeyLoginAuthCallback iOneKeyLoginAuthCallback) {
        if (i == 1000) {
            mOneKeyStage = com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.OneKeyStage.GET_TOKEN_SUCCEED;
            try {
                java.lang.String strOptString = new org.json.JSONObject(str).optString("token");
                if (android.text.TextUtils.isEmpty(strOptString)) {
                    if (iOneKeyLoginAuthCallback != null) {
                        iOneKeyLoginAuthCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.ONEKEY_LOGIN_GET_TOKEN_ERROR, "token empty");
                    }
                    com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportOneKeyLoginError(com.mihoyo.platform.account.sdk.constant.OneKeyLoginErrCode.SHANYAN.getCode(), "token empty!");
                    com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm(module, (16 & 2) != 0 ? null : "get_token", -3, "token empty!", (16 & 16) != 0 ? null : null);
                } else if (iOneKeyLoginAuthCallback != null) {
                    kotlin.jvm.internal.K.o(strOptString, "token");
                    iOneKeyLoginAuthCallback.onSuccess(strOptString);
                }
            } catch (java.lang.Exception e) {
                if (iOneKeyLoginAuthCallback != null) {
                    iOneKeyLoginAuthCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.ONEKEY_LOGIN_GET_TOKEN_ERROR, java.lang.String.valueOf(e.getMessage()));
                }
                com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm(module, (16 & 2) != 0 ? null : "get_token", -3, java.lang.String.valueOf(e.getMessage()), (16 & 16) != 0 ? null : null);
                com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils = com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE;
                int code = com.mihoyo.platform.account.sdk.constant.OneKeyLoginErrCode.SHANYAN.getCode();
                java.lang.String message = e.getMessage();
                if (message == null) {
                    message = "token invalid!";
                }
                porteReportUtils.reportOneKeyLoginError(code, message);
            }
        } else {
            mOneKeyStage = com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.OneKeyStage.GET_TOKEN_FAILED;
            oneKeyLoginInfo = null;
            if (iOneKeyLoginAuthCallback != null) {
                iOneKeyLoginAuthCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.ONEKEY_LOGIN_GET_TOKEN_ERROR, "response: " + i + ' ' + str);
            }
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm(module, "get_token", -3, "get token response failed", Ny.o0.M(new Ky.V[]{Ky.r0.a(Mt.a.e, java.lang.Integer.valueOf(i)), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, str)}));
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportOneKeyLoginError(com.mihoyo.platform.account.sdk.constant.OneKeyLoginErrCode.SHANYAN.getCode(), "response: " + i + ' ' + str);
        }
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getEnv() == com.mihoyo.platform.account.sdk.PorteEnv.DEV) {
            boolean scripCache = com.chuanglan.shanyan_sdk.OneKeyLoginManager.getInstance().getScripCache(porteInfo.getApplicationContext());
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.i("shanyan getScripCache after loginAuth: " + scripCache);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTimeOutForPreLogin(int i) {
        try {
            com.chuanglan.shanyan_sdk.OneKeyLoginManager.getInstance().setTimeOutForPreLogin(i);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo getOneKeyLoginInfo() {
        return oneKeyLoginInfo;
    }

    @D60.m
    public final java.lang.Integer getOneKeyLoginType() {
        com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo oneKeyLoginInfo2 = oneKeyLoginInfo;
        java.lang.String operatorType = oneKeyLoginInfo2 != null ? oneKeyLoginInfo2.getOperatorType() : null;
        if (operatorType == null) {
            return null;
        }
        int iHashCode = operatorType.hashCode();
        if (iHashCode == 2072138) {
            if (operatorType.equals("CMCC")) {
                return java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.OneKeyLoginType.CMCC.getType());
            }
            return null;
        }
        if (iHashCode == 2078865) {
            if (operatorType.equals("CTCC")) {
                return java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.OneKeyLoginType.CTCC.getType());
            }
            return null;
        }
        if (iHashCode == 2079826 && operatorType.equals("CUCC")) {
            return java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.OneKeyLoginType.CUCC.getType());
        }
        return null;
    }

    public final int getSimCount() {
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        if (porteInfo.getApplicationContext() == null) {
            return -1;
        }
        return com.chuanglan.shanyan_sdk.OneKeyLoginManager.getInstance().currentSimCounts(porteInfo.getApplicationContext());
    }

    public final void init$passport_sdk_release(@D60.m com.mihoyo.platform.account.sdk.callback.IOneKeyLoginGetPhoneCallback iOneKeyLoginGetPhoneCallback, int i) {
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils porteH5logUtils = com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE;
        porteH5logUtils.report(module, "init", Ny.o0.M(new Ky.V[]{Ky.r0.a(org.eclipse.jgit.transport.W0.u, java.lang.Integer.valueOf(i)), Ky.r0.a("third_version", "2.4.5.2")}));
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        java.lang.String shanyanId = porteInfo.getShanyanId();
        if (porteInfo.getApplicationContext() != null && shanyanId.length() != 0) {
            com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager.INSTANCE.whenBoxReady(new com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils$init$1(iOneKeyLoginGetPhoneCallback, i, shanyanId), 2000L);
            return;
        }
        if (iOneKeyLoginGetPhoneCallback != null) {
            iOneKeyLoginGetPhoneCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.ONEKEY_LOGIN_INIT_ERROR, "param error");
        }
        porteH5logUtils.alarm(module, (16 & 2) != 0 ? null : "init", -1, "appid: " + shanyanId, (16 & 16) != 0 ? null : null);
    }

    public final void loginAuth$passport_sdk_release(@D60.m final com.mihoyo.platform.account.sdk.callback.IOneKeyLoginAuthCallback iOneKeyLoginAuthCallback) {
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils porteH5logUtils = com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE;
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.report$default(porteH5logUtils, module, "get_token", null, 4, null);
        if (mOneKeyStage.compareTo(com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.OneKeyStage.GET_PHONE_SUCCEED) < 0) {
            if (iOneKeyLoginAuthCallback != null) {
                iOneKeyLoginAuthCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.ONEKEY_LOGIN_GET_TOKEN_ERROR, "shanyan not get phone!");
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportOneKeyLoginError(com.mihoyo.platform.account.sdk.constant.OneKeyLoginErrCode.SHANYAN.getCode(), "shanyan not get phone!");
            return;
        }
        com.chuanglan.shanyan_sdk.OneKeyLoginManager oneKeyLoginManager = com.chuanglan.shanyan_sdk.OneKeyLoginManager.getInstance();
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        porteH5logUtils.report(module, "get_token", Ny.o0.M(new Ky.V[]{Ky.r0.a("operator", oneKeyLoginManager.getOperatorType(porteInfo.getApplicationContext()))}));
        if (porteInfo.getEnv() == com.mihoyo.platform.account.sdk.PorteEnv.DEV) {
            boolean scripCache = com.chuanglan.shanyan_sdk.OneKeyLoginManager.getInstance().getScripCache(porteInfo.getApplicationContext());
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.i("shanyan getScripCache before loginAuth: " + scripCache);
        }
        com.chuanglan.shanyan_sdk.OneKeyLoginManager.getInstance().loginAuth(new com.chuanglan.shanyan_sdk.listener.LoginAuthListener() { // from class: com.mihoyo.platform.account.sdk.login.shanyan.e
            public final void getLoginTokenStatus(int i, java.lang.String str) {
                com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.loginAuth$lambda$7(iOneKeyLoginAuthCallback, i, str);
            }
        });
    }

    public final void setOneKeyLoginInfo(@D60.m com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo oneKeyLoginInfo2) {
        oneKeyLoginInfo = oneKeyLoginInfo2;
    }
}
