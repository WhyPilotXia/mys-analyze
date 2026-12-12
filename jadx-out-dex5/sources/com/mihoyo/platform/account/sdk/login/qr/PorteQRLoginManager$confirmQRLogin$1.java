package com.mihoyo.platform.account.sdk.login.qr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteQRLoginManager$confirmQRLogin$1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>>, Ky.N0> {
    final /* synthetic */ android.app.Activity $activity;
    final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IQRLoginCallback $callback;

    /* renamed from: com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$confirmQRLogin$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<com.mihoyo.platform.account.sdk.entity.LoginEntity, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IQRLoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback) {
            super(1);
            this.$callback = iQRLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.mihoyo.platform.account.sdk.entity.LoginEntity) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l com.mihoyo.platform.account.sdk.entity.LoginEntity loginEntity) {
            kotlin.jvm.internal.K.p(loginEntity, "it");
            com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback = this.$callback;
            if (iQRLoginCallback != null) {
                iQRLoginCallback.onSuccess();
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils = com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE;
            com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity scannedAppInfo = com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager.INSTANCE.getScannedAppInfo();
            porteReportUtils.reportConfirmQRLoginFinish(1, scannedAppInfo != null ? scannedAppInfo.getClientType() : null);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$confirmQRLogin$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IQRLoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback) {
            super(2);
            this.$callback = iQRLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
            invoke(((java.lang.Number) obj).intValue(), (java.lang.String) obj2);
            return Ky.N0.a;
        }

        public final void invoke(int i, @D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
            com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback = this.$callback;
            if (iQRLoginCallback != null) {
                iQRLoginCallback.onFailed(i, str);
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$confirmQRLogin$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Integer, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IQRLoginCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback) {
            super(1);
            this.$callback = iQRLoginCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke(((java.lang.Number) obj).intValue());
            return Ky.N0.a;
        }

        public final void invoke(int i) {
            com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback = this.$callback;
            if (iQRLoginCallback != null) {
                iQRLoginCallback.onCancel(i);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PorteQRLoginManager$confirmQRLogin$1(com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback, android.app.Activity activity) {
        super(1);
        this.$callback = iQRLoginCallback;
        this.$activity = activity;
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>>) obj);
        return Ky.N0.a;
    }

    public final void invoke(@D60.l X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<java.lang.Object>> tVar) {
        java.lang.String message;
        java.lang.Integer retCode;
        java.lang.String message2;
        java.lang.Integer retCode2;
        kotlin.jvm.internal.K.p(tVar, "it");
        com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
        if (commonResponse != null && commonResponse.isSuccess$passport_sdk_release()) {
            com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback = this.$callback;
            if (iQRLoginCallback != null) {
                iQRLoginCallback.onSuccess();
            }
            com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils = com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE;
            com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity scannedAppInfo = com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager.INSTANCE.getScannedAppInfo();
            porteReportUtils.reportConfirmQRLoginFinish(1, scannedAppInfo != null ? scannedAppInfo.getClientType() : null);
            return;
        }
        com.mihoyo.platform.account.sdk.login.LoginManager loginManager = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE;
        if (loginManager.processRisk(this.$activity, com.mihoyo.platform.account.sdk.constant.LoginType.QR_LOGIN.getType(), "", tVar, new com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$confirmQRLogin$1.AnonymousClass1(this.$callback), new com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$confirmQRLogin$1.AnonymousClass2(this.$callback), new com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager$confirmQRLogin$1.AnonymousClass3(this.$callback))) {
            return;
        }
        com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse2 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
        if (commonResponse2 == null || !commonResponse2.isTokenInvalid$passport_sdk_release()) {
            com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils2 = com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE;
            com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity scannedAppInfo2 = com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager.INSTANCE.getScannedAppInfo();
            porteReportUtils2.reportConfirmQRLoginFinish(2, scannedAppInfo2 != null ? scannedAppInfo2.getClientType() : null);
            com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback2 = this.$callback;
            if (iQRLoginCallback2 != null) {
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse3 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                int iB = (commonResponse3 == null || (retCode = commonResponse3.getRetCode()) == null) ? tVar.b() : retCode.intValue();
                com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse4 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
                if (commonResponse4 == null || (message = commonResponse4.getMessage()) == null) {
                    message = com.mihoyo.platform.account.sdk.constant.Tips.NETWORK_ERR_TIP;
                }
                iQRLoginCallback2.onFailed(iB, message);
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper porteCustomUIHelper = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE;
        if (porteCustomUIHelper.getLogoutHandler$passport_sdk_release() != null) {
            kotlin.jvm.functions.Function2<com.mihoyo.platform.account.sdk.constant.LogoutType, com.mihoyo.platform.account.sdk.bean.Account, Ky.N0> logoutHandler$passport_sdk_release = porteCustomUIHelper.getLogoutHandler$passport_sdk_release();
            if (logoutHandler$passport_sdk_release != null) {
                logoutHandler$passport_sdk_release.invoke(com.mihoyo.platform.account.sdk.constant.LogoutType.TOKEN, com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release());
            }
        } else {
            loginManager.logout(com.mihoyo.platform.account.sdk.constant.LogoutType.TOKEN, com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release(), null);
        }
        com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils3 = com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE;
        com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity scannedAppInfo3 = com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager.INSTANCE.getScannedAppInfo();
        porteReportUtils3.reportConfirmQRLoginFinish(2, scannedAppInfo3 != null ? scannedAppInfo3.getClientType() : null);
        com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback3 = this.$callback;
        if (iQRLoginCallback3 != null) {
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse5 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            int iIntValue = (commonResponse5 == null || (retCode2 = commonResponse5.getRetCode()) == null) ? -100 : retCode2.intValue();
            com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse6 = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
            if (commonResponse6 == null || (message2 = commonResponse6.getMessage()) == null) {
                message2 = "登录态失效，请重新登录";
            }
            iQRLoginCallback3.onFailed(iIntValue, message2);
        }
    }
}
