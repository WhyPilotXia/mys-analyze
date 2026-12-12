package com.mihoyo.platform.account.sdk.risk.web;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class UnLockWebHelper {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.risk.web.UnLockWebHelper INSTANCE = new com.mihoyo.platform.account.sdk.risk.web.UnLockWebHelper();

    private UnLockWebHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openUnlockAccountWeb(android.app.Activity activity, final com.mihoyo.platform.account.sdk.callback.IUnlockAccountCallback iUnlockAccountCallback, java.lang.String str) {
        lz.o<android.content.Context, java.lang.String, java.lang.Boolean, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener, Ky.N0> webHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getWebHandler$passport_sdk_release();
        if (webHandler$passport_sdk_release == null) {
            return;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        sb.append(porteInfo.getWebPlatBaseUrl$passport_sdk_release());
        sb.append("?client_type=");
        sb.append(porteInfo.getClientType());
        sb.append("&game_biz=");
        sb.append(porteInfo.getGameBiz());
        sb.append("&app_id=");
        sb.append(porteInfo.getAppId());
        sb.append("&app_version=");
        sb.append(porteInfo.getAppVersion());
        sb.append("&succ_back_type=resultCallback%3Aunlock&fail_back_type=resultCallback%3Aunlock#/account/unlock");
        java.lang.String string = sb.toString();
        if (str.length() > 0) {
            string = string + "?account=" + str;
        }
        com.mihoyo.platform.account.sdk.webview.js.JsFactory.INSTANCE.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_RESULT_CALLBACK_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.webview.js.WebNotifyBridge(new com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback() { // from class: com.mihoyo.platform.account.sdk.risk.web.UnLockWebHelper$openUnlockAccountWeb$notifyCallback$1
            @Override // com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback
            public void onNotify(@D60.l com.mihoyo.platform.account.sdk.webview.js.WebNotifyData webNotifyData) {
                kotlin.jvm.internal.K.p(webNotifyData, "data");
                if (kotlin.jvm.internal.K.g(webNotifyData.getType(), "unlock")) {
                    com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper porteWebViewHelper = com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE;
                    porteWebViewHelper.unRegisterJSBridge$passport_sdk_release();
                    if (webNotifyData.getCode() == 0) {
                        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(rs.C1539a.h, "open_unlock_web", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, "unlock account success")}));
                        iUnlockAccountCallback.onSuccess();
                    } else {
                        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(rs.C1539a.h, "open_unlock_web", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, "unlock account cancel")}));
                        iUnlockAccountCallback.onCancel();
                    }
                    com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.webCallClose$passport_sdk_release$default(porteWebViewHelper, false, 1, null);
                }
            }
        }));
        webHandler$passport_sdk_release.invoke(activity, string, java.lang.Boolean.FALSE, new com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener() { // from class: com.mihoyo.platform.account.sdk.risk.web.UnLockWebHelper.openUnlockAccountWeb.1
            {
                super(false, 1, null);
            }

            @Override // com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener
            public void onCloseButtonClick() {
                super.onCloseButtonClick();
                com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(rs.C1539a.h, "open_unlock_web", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, "close unlock web")}));
                iUnlockAccountCallback.onCancel();
            }
        });
    }

    public final <T> boolean dealAccountLock(@D60.l final android.app.Activity activity, @D60.l X60.t<com.mihoyo.platform.account.sdk.network.CommonResponse<T>> tVar, @D60.l final java.lang.String str, @D60.l final kotlin.jvm.functions.Function0<Ky.N0> function0, @D60.l final kotlin.jvm.functions.Function0<Ky.N0> function02) {
        Ky.N0 n0;
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(tVar, "response");
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT);
        kotlin.jvm.internal.K.p(function0, "passedAction");
        kotlin.jvm.internal.K.p(function02, "cancelAction");
        com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse = (com.mihoyo.platform.account.sdk.network.CommonResponse) tVar.a();
        if (commonResponse != null && !commonResponse.isAccountLock$passport_sdk_release()) {
            return false;
        }
        lz.q<android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener, Ky.N0> unlockAccountDialogHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getUnlockAccountDialogHandler$passport_sdk_release();
        if (unlockAccountDialogHandler$passport_sdk_release != null) {
            com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportAccountLock(com.mihoyo.platform.account.sdk.constant.AccountLockStage.OPEN_ACCOUNT_LOCK_DIALOG.getStage());
            unlockAccountDialogHandler$passport_sdk_release.invoke(activity, com.mihoyo.platform.account.sdk.constant.Tips.ACCOUNT_LOCK_TITLE, com.mihoyo.platform.account.sdk.constant.Tips.ACCOUNT_LOCK_TEXT, "取消", com.mihoyo.platform.account.sdk.constant.Tips.GO_TO_UNLOCK, new com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener() { // from class: com.mihoyo.platform.account.sdk.risk.web.UnLockWebHelper$dealAccountLock$1$1
                @Override // com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener
                public void onNegativeButtonClick() {
                    com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(rs.C1539a.h, "deal_account_lock", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, "cancel account lock")}));
                    com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportLoginFinish$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, false, null, 2, null);
                    function02.invoke();
                }

                @Override // com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener
                public void onPositiveButtonClick() {
                    com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report(rs.C1539a.h, "deal_account_lock", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, "open account lock")}));
                    com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportAccountLock(com.mihoyo.platform.account.sdk.constant.AccountLockStage.CLICK_LOCK_ACCOUNT.getStage());
                    com.mihoyo.platform.account.sdk.risk.web.UnLockWebHelper unLockWebHelper = com.mihoyo.platform.account.sdk.risk.web.UnLockWebHelper.INSTANCE;
                    android.app.Activity activity2 = activity;
                    final kotlin.jvm.functions.Function0<Ky.N0> function03 = function0;
                    final kotlin.jvm.functions.Function0<Ky.N0> function04 = function02;
                    unLockWebHelper.openUnlockAccountWeb(activity2, new com.mihoyo.platform.account.sdk.callback.IUnlockAccountCallback() { // from class: com.mihoyo.platform.account.sdk.risk.web.UnLockWebHelper$dealAccountLock$1$1$onPositiveButtonClick$1
                        @Override // com.mihoyo.platform.account.sdk.callback.IUnlockAccountCallback
                        public void onCancel() {
                            com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportLoginFinish$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, false, null, 2, null);
                            function04.invoke();
                        }

                        @Override // com.mihoyo.platform.account.sdk.callback.IUnlockAccountCallback
                        public void onSuccess() {
                            com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportLoginFinish$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, false, null, 2, null);
                            function03.invoke();
                        }
                    }, str);
                }
            });
            n0 = Ky.N0.a;
        } else {
            n0 = null;
        }
        return n0 != null;
    }
}
