package com.mihoyo.platform.account.sdk.risk.web;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RiskWebHelper {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.risk.web.RiskWebHelper INSTANCE = new com.mihoyo.platform.account.sdk.risk.web.RiskWebHelper();

    @D60.m
    private static com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback verifyCallback;

    private RiskWebHelper() {
    }

    private final java.lang.String getAuthUrl(java.lang.String str, java.lang.String str2) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        sb.append(porteInfo.getWebPlatBaseUrl$passport_sdk_release());
        sb.append("?action_ticket=");
        sb.append(str);
        sb.append("&action_type=");
        sb.append(str2);
        sb.append("&client_type=");
        sb.append(porteInfo.getClientType());
        sb.append("&game_biz=");
        sb.append(porteInfo.getGameBiz());
        sb.append("&app_id=");
        sb.append(porteInfo.getAppId());
        sb.append("&app_version=");
        sb.append(porteInfo.getAppVersion());
        sb.append("&layout=2#/security-verification");
        return sb.toString();
    }

    private final java.lang.String getBindPhoneUrl(java.lang.String str) {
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
        sb.append("&succ_back_type=resultCallback%3AbindMobile&fail_back_type=resultCallback%3AbindMobile#/bind/mobile?tid=");
        sb.append(str);
        return sb.toString();
    }

    private final void openWeb(android.app.Activity activity, java.lang.String str, com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback) {
        lz.o<android.content.Context, java.lang.String, java.lang.Boolean, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener, Ky.N0> webHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getWebHandler$passport_sdk_release();
        if (webHandler$passport_sdk_release == null) {
            return;
        }
        com.mihoyo.platform.account.sdk.webview.js.JsFactory.INSTANCE.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_RESULT_CALLBACK_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.webview.js.WebNotifyBridge(new com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback() { // from class: com.mihoyo.platform.account.sdk.risk.web.RiskWebHelper$openWeb$notifyCallback$1
            @Override // com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback
            public void onNotify(@D60.l com.mihoyo.platform.account.sdk.webview.js.WebNotifyData webNotifyData) {
                kotlin.jvm.internal.K.p(webNotifyData, "data");
                if (kotlin.jvm.internal.K.g(webNotifyData.getType(), "bindMobile")) {
                    if (webNotifyData.getCode() == 0) {
                        com.mihoyo.platform.account.sdk.risk.web.RiskWebHelper.INSTANCE.callbackSuccess();
                    } else {
                        com.mihoyo.platform.account.sdk.risk.web.RiskWebHelper riskWebHelper = com.mihoyo.platform.account.sdk.risk.web.RiskWebHelper.INSTANCE;
                        int code = webNotifyData.getCode();
                        java.lang.String message = webNotifyData.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        riskWebHelper.callbackFailed(code, message);
                    }
                    com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.webCallClose$passport_sdk_release$default(com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE, false, 1, null);
                }
            }
        }));
        com.mihoyo.platform.account.sdk.webview.js.VerifyCallbackBridge.Companion.registerCallback(new com.mihoyo.platform.account.sdk.webview.js.VerifyCallbackBridge.IWebVerifyCallback() { // from class: com.mihoyo.platform.account.sdk.risk.web.RiskWebHelper.openWeb.1
            @Override // com.mihoyo.platform.account.sdk.webview.js.VerifyCallbackBridge.IWebVerifyCallback
            public void onFailed(int i, @D60.l java.lang.String str2) {
                kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                com.mihoyo.platform.account.sdk.risk.web.RiskWebHelper.INSTANCE.callbackFailed(i, str2);
            }

            @Override // com.mihoyo.platform.account.sdk.webview.js.VerifyCallbackBridge.IWebVerifyCallback
            public void onSuccess() {
                com.mihoyo.platform.account.sdk.risk.web.RiskWebHelper.INSTANCE.callbackSuccess();
            }
        });
        verifyCallback = iRiskVerifyCallback;
        webHandler$passport_sdk_release.invoke(activity, str, java.lang.Boolean.FALSE, new com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener() { // from class: com.mihoyo.platform.account.sdk.risk.web.RiskWebHelper.openWeb.2
            @Override // com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener
            public void onCloseButtonClick() {
                super.onCloseButtonClick();
                com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback2 = com.mihoyo.platform.account.sdk.risk.web.RiskWebHelper.verifyCallback;
                if (iRiskVerifyCallback2 != null) {
                    iRiskVerifyCallback2.onCancel(com.mihoyo.platform.account.sdk.risk.RiskError.WEB_CANCEL.getType());
                }
                com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportRiskVerify(com.mihoyo.platform.account.sdk.constant.RiskReportStage.CLOSE_VIEW.getStage());
                com.mihoyo.platform.account.sdk.risk.web.RiskWebHelper riskWebHelper = com.mihoyo.platform.account.sdk.risk.web.RiskWebHelper.INSTANCE;
                com.mihoyo.platform.account.sdk.risk.web.RiskWebHelper.verifyCallback = null;
                com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("risk", "risk_web", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, Mt.f.d)}));
            }
        });
        com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback2 = verifyCallback;
        if (iRiskVerifyCallback2 != null) {
            iRiskVerifyCallback2.onStageChange(com.mihoyo.platform.account.sdk.risk.RiskStage.WEB_VERIFY_START);
        }
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportRiskVerify(com.mihoyo.platform.account.sdk.constant.RiskReportStage.OPEN_VIEW.getStage());
    }

    public final void callbackFailed(int i, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.unRegisterJSBridge$passport_sdk_release();
        com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback = verifyCallback;
        if (iRiskVerifyCallback != null) {
            iRiskVerifyCallback.onFailed(i, str);
        }
        verifyCallback = null;
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportRiskVerify(com.mihoyo.platform.account.sdk.constant.RiskReportStage.FAILED.getStage());
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("risk", "risk_web", Ny.o0.M(new Ky.V[]{Ky.r0.a("risk_type", com.mihoyo.platform.account.sdk.constant.PorteConst.BIND_MOBILE), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, "failed, code:" + i + " msg:" + str)}));
        com.mihoyo.platform.account.sdk.callback.ILoginFlowErrorListener loginFlowErrorListener = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.getLoginFlowErrorListener();
        if (loginFlowErrorListener != null) {
            loginFlowErrorListener.onRiskVerifyError(i, str);
        }
    }

    public final void callbackSuccess() {
        com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.unRegisterJSBridge$passport_sdk_release();
        com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback = verifyCallback;
        if (iRiskVerifyCallback != null) {
            iRiskVerifyCallback.onSuccess();
        }
        verifyCallback = null;
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportRiskVerify(com.mihoyo.platform.account.sdk.constant.RiskReportStage.SUCCEED.getStage());
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("risk", "risk_web", Ny.o0.M(new Ky.V[]{Ky.r0.a("risk_type", com.mihoyo.platform.account.sdk.constant.PorteConst.BIND_MOBILE), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, Mt.f.b)}));
    }

    public final void openAuthWeb(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "ticket");
        kotlin.jvm.internal.K.p(str2, "actionType");
        kotlin.jvm.internal.K.p(iRiskVerifyCallback, Mt.a.b);
        openWeb(activity, getAuthUrl(str, str2), iRiskVerifyCallback);
    }

    public final void processBindPhone(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.l com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback iRiskVerifyCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "actionType");
        kotlin.jvm.internal.K.p(iRiskVerifyCallback, Mt.a.b);
        com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper porteWebViewHelper = com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE;
        java.lang.String strGenerateRandomSequence$passport_sdk_release = porteWebViewHelper.generateRandomSequence$passport_sdk_release(8);
        porteWebViewHelper.syncCookies$passport_sdk_release(getBindPhoneUrl(strGenerateRandomSequence$passport_sdk_release), porteWebViewHelper.getCookieList$passport_sdk_release(strGenerateRandomSequence$passport_sdk_release, str, str2, str3), false);
        openWeb(activity, getBindPhoneUrl(strGenerateRandomSequence$passport_sdk_release), iRiskVerifyCallback);
    }
}
