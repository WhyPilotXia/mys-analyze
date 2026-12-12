package com.mihoyo.platform.account.sdk.report;

@kotlin.jvm.internal.r0({"SMAP\nPorteUITracking.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PorteUITracking.kt\ncom/mihoyo/platform/account/sdk/report/PorteUITracking\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteUITracking {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.report.PorteUITracking INSTANCE = new com.mihoyo.platform.account.sdk.report.PorteUITracking();

    /* renamed from: com.mihoyo.platform.account.sdk.report.PorteUITracking$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> {
        public static final com.mihoyo.platform.account.sdk.report.PorteUITracking.AnonymousClass1 INSTANCE = new com.mihoyo.platform.account.sdk.report.PorteUITracking.AnonymousClass1();

        public AnonymousClass1() {
            super(2);
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
            invoke((java.lang.Integer) obj, (java.lang.String) obj2);
            return Ky.N0.a;
        }

        public final void invoke(@D60.m java.lang.Integer num, @D60.m java.lang.String str) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportOneKeyLogin(com.mihoyo.platform.account.sdk.constant.OneKeyLoginStage.ONEKEY_LOGIN_FAILED.getStage(), num, str);
        }
    }

    static {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.setOneKeyLoginErrorReportInvoke$passport_sdk_release(com.mihoyo.platform.account.sdk.report.PorteUITracking.AnonymousClass1.INSTANCE);
    }

    private PorteUITracking() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void reportAuthLogin$default(com.mihoyo.platform.account.sdk.report.PorteUITracking porteUITracking, int i, java.util.HashMap map, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            map = new java.util.HashMap();
        }
        porteUITracking.reportAuthLogin(i, map);
    }

    public static /* synthetic */ void reportOneKeyLogin$default(com.mihoyo.platform.account.sdk.report.PorteUITracking porteUITracking, int i, java.lang.Integer num, java.lang.String str, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        if ((i2 & 4) != 0) {
            str = null;
        }
        porteUITracking.reportOneKeyLogin(i, num, str);
    }

    public final void reportAccountLock(int i) {
        lz.r<java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.String, java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> mysTrackInvoke = com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.getMysTrackInvoke();
        if (mysTrackInvoke != null) {
            mysTrackInvoke.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.PorteActionType.MYS_ACCOUNT_LOCK.getActionId()), java.lang.Integer.valueOf(i), (java.lang.Object) null, (java.lang.Object) null, (java.lang.Object) null, (java.lang.Object) null, (java.lang.Object) null);
        }
    }

    public final void reportAuthLogin(int i, @D60.m java.util.HashMap<java.lang.String, java.lang.Object> map) {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils = com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE;
        lz.r<java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.String, java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> mysTrackInvoke = porteReportUtils.getMysTrackInvoke();
        if (mysTrackInvoke != null) {
            mysTrackInvoke.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.PorteActionType.AUTH_LOGIN.getActionId()), java.lang.Integer.valueOf(i), (java.lang.Object) null, (java.lang.Object) null, (java.lang.Object) null, (java.lang.Object) null, map);
        }
        lz.n<java.lang.Integer, java.lang.Integer, java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> trackInvoke = porteReportUtils.getTrackInvoke();
        if (trackInvoke != null) {
            trackInvoke.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ActionType.AUTH_LOGIN.getActionId()), java.lang.Integer.valueOf(i), map);
        }
    }

    public final void reportOneKeyLogin(int i, @D60.m java.lang.Integer num, @D60.m java.lang.String str) {
        java.lang.Integer onekeyLoginType = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getOnekeyLoginType();
        java.util.HashMap map = new java.util.HashMap();
        map.put("sim_count", java.lang.String.valueOf(com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.INSTANCE.getSimCount()));
        com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils = com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE;
        lz.r<java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.String, java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> mysTrackInvoke = porteReportUtils.getMysTrackInvoke();
        if (mysTrackInvoke != null) {
            mysTrackInvoke.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.PorteActionType.MYS_ONEKEY_LOGIN.getActionId()), java.lang.Integer.valueOf(i), onekeyLoginType, (java.lang.Object) null, num, str, map);
        }
        lz.n<java.lang.Integer, java.lang.Integer, java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> trackInvoke = porteReportUtils.getTrackInvoke();
        if (trackInvoke != null) {
            int type = com.mihoyo.platform.account.sdk.constant.OneKeyLoginType.CMCC.getType();
            if (onekeyLoginType != null && onekeyLoginType.intValue() == type) {
                trackInvoke.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ActionType.ONEKEY_LOGIN_CMCC.getActionId()), java.lang.Integer.valueOf(i), (java.lang.Object) null);
                return;
            }
            int type2 = com.mihoyo.platform.account.sdk.constant.OneKeyLoginType.CTCC.getType();
            if (onekeyLoginType != null && onekeyLoginType.intValue() == type2) {
                trackInvoke.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ActionType.ONEKEY_LOGIN_CTCC.getActionId()), java.lang.Integer.valueOf(i), (java.lang.Object) null);
                return;
            }
            int type3 = com.mihoyo.platform.account.sdk.constant.OneKeyLoginType.CUCC.getType();
            if (onekeyLoginType != null && onekeyLoginType.intValue() == type3) {
                trackInvoke.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ActionType.ONEKEY_LOGIN_CUCC.getActionId()), java.lang.Integer.valueOf(i), (java.lang.Object) null);
            }
        }
    }

    public final void reportPwdLogin(int i) {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils = com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE;
        lz.r<java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.String, java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> mysTrackInvoke = porteReportUtils.getMysTrackInvoke();
        if (mysTrackInvoke != null) {
            mysTrackInvoke.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.PorteActionType.MYS_PWD_LOGIN.getActionId()), java.lang.Integer.valueOf(i), (java.lang.Object) null, (java.lang.Object) null, (java.lang.Object) null, (java.lang.Object) null, (java.lang.Object) null);
        }
        lz.n<java.lang.Integer, java.lang.Integer, java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> trackInvoke = porteReportUtils.getTrackInvoke();
        if (trackInvoke != null) {
            trackInvoke.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ActionType.PWD_LOGIN.getActionId()), java.lang.Integer.valueOf(i), (java.lang.Object) null);
        }
    }

    public final void reportQRLogin(int i) {
        java.util.HashMap map = new java.util.HashMap();
        com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity scannedAppInfo = com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager.INSTANCE.getScannedAppInfo();
        if (scannedAppInfo != null) {
            map.put("client_type", java.lang.String.valueOf(scannedAppInfo.getClientType()));
            map.put("app_id", java.lang.String.valueOf(scannedAppInfo.getAppId()));
            map.put("app_name", java.lang.String.valueOf(scannedAppInfo.getAppName()));
            map.put("created_at", java.lang.String.valueOf(scannedAppInfo.getCreateTime()));
            map.put("account_disp_name", java.lang.String.valueOf(scannedAppInfo.getAccountName()));
        }
        com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils = com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE;
        lz.r<java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.String, java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> mysTrackInvoke = porteReportUtils.getMysTrackInvoke();
        if (mysTrackInvoke != null) {
            mysTrackInvoke.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.PorteActionType.MYS_QR_LOGIN.getActionId()), java.lang.Integer.valueOf(i), (java.lang.Object) null, (java.lang.Object) null, (java.lang.Object) null, (java.lang.Object) null, map);
        }
        lz.n<java.lang.Integer, java.lang.Integer, java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> trackInvoke = porteReportUtils.getTrackInvoke();
        if (trackInvoke != null) {
            trackInvoke.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ActionType.QR_LOGIN.getActionId()), java.lang.Integer.valueOf(i), map);
        }
    }

    public final void reportSmsLogin(int i) {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils = com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE;
        lz.r<java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.String, java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> mysTrackInvoke = porteReportUtils.getMysTrackInvoke();
        if (mysTrackInvoke != null) {
            mysTrackInvoke.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.PorteActionType.MYS_SMS_LOGIN.getActionId()), java.lang.Integer.valueOf(i), (java.lang.Object) null, (java.lang.Object) null, (java.lang.Object) null, (java.lang.Object) null, (java.lang.Object) null);
        }
        lz.n<java.lang.Integer, java.lang.Integer, java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> trackInvoke = porteReportUtils.getTrackInvoke();
        if (trackInvoke != null) {
            trackInvoke.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.ActionType.SMS_LOGIN.getActionId()), java.lang.Integer.valueOf(i), (java.lang.Object) null);
        }
    }
}
