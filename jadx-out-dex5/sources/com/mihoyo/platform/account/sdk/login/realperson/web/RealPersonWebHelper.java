package com.mihoyo.platform.account.sdk.login.realperson.web;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RealPersonWebHelper {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.login.realperson.web.RealPersonWebHelper INSTANCE = new com.mihoyo.platform.account.sdk.login.realperson.web.RealPersonWebHelper();

    private RealPersonWebHelper() {
    }

    private final java.lang.String formatUrl(java.lang.String str) {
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
        sb.append("&verify_type=");
        sb.append(str);
        sb.append("&layout=2#/verify/realperson");
        return sb.toString();
    }

    private final java.lang.String formatUrlNew(java.lang.String str, java.lang.String str2) {
        java.lang.String str3;
        if (str2 == null || str2.length() == 0) {
            str3 = "&action_type=" + str;
        } else {
            str3 = "&action_type=" + str + "&scene_type=" + str2;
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
        sb.append(str3);
        sb.append("&layout=2#/verify/realperson");
        return sb.toString();
    }

    private final void openUrl(java.lang.String str, android.app.Activity activity, final com.mihoyo.platform.account.sdk.login.realperson.IPorteRealPersonCallback iPorteRealPersonCallback) {
        com.mihoyo.platform.account.sdk.login.realperson.RealPersonTracking.INSTANCE.realPersonStart();
        lz.o<android.content.Context, java.lang.String, java.lang.Boolean, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener, Ky.N0> webHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getWebHandler$passport_sdk_release();
        if (webHandler$passport_sdk_release == null) {
            return;
        }
        com.mihoyo.platform.account.sdk.webview.js.JsFactory.INSTANCE.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_RESULT_CALLBACK_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.webview.js.WebNotifyBridge(new com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback() { // from class: com.mihoyo.platform.account.sdk.login.realperson.web.RealPersonWebHelper$openUrl$notifyCallback$1
            @Override // com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback
            public void onNotify(@D60.l com.mihoyo.platform.account.sdk.webview.js.WebNotifyData webNotifyData) {
                kotlin.jvm.internal.K.p(webNotifyData, "data");
                if (kotlin.jvm.internal.K.g(webNotifyData.getType(), "realPerson")) {
                    int code = webNotifyData.getCode();
                    if (code == 0) {
                        com.mihoyo.platform.account.sdk.login.realperson.RealPersonTracking.INSTANCE.realPersonSucceed();
                        com.mihoyo.platform.account.sdk.PorteAccountManager porteAccountManager = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE;
                        com.mihoyo.platform.account.sdk.bean.Account currentAccount = porteAccountManager.getCurrentAccount();
                        if (currentAccount != null) {
                            com.mihoyo.platform.account.sdk.bean.Account.update$default(currentAccount, java.lang.Boolean.FALSE, null, null, null, 14, null);
                            porteAccountManager.saveAccount$passport_sdk_release(currentAccount);
                        }
                        com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.unRegisterJSBridge$passport_sdk_release();
                        com.mihoyo.platform.account.sdk.login.realperson.IPorteRealPersonCallback iPorteRealPersonCallback2 = iPorteRealPersonCallback;
                        if (iPorteRealPersonCallback2 != null) {
                            iPorteRealPersonCallback2.onSuccess(webNotifyData.getActionType(), webNotifyData.getActionTicket());
                        }
                    } else if (code == 1) {
                        com.mihoyo.platform.account.sdk.login.realperson.RealPersonTracking.INSTANCE.realPersonFailed();
                        com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.unRegisterJSBridge$passport_sdk_release();
                        com.mihoyo.platform.account.sdk.login.realperson.IPorteRealPersonCallback iPorteRealPersonCallback3 = iPorteRealPersonCallback;
                        if (iPorteRealPersonCallback3 != null) {
                            iPorteRealPersonCallback3.onSkip();
                        }
                    }
                    com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.webCallClose$passport_sdk_release$default(com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE, false, 1, null);
                }
            }
        }));
        webHandler$passport_sdk_release.invoke(activity, str, java.lang.Boolean.FALSE, new com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener() { // from class: com.mihoyo.platform.account.sdk.login.realperson.web.RealPersonWebHelper.openUrl.1
            {
                super(false, 1, null);
            }

            @Override // com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener
            public void onCloseButtonClick() {
                super.onCloseButtonClick();
                com.mihoyo.platform.account.sdk.login.realperson.RealPersonTracking.INSTANCE.realPersonFailed();
                com.mihoyo.platform.account.sdk.login.realperson.IPorteRealPersonCallback iPorteRealPersonCallback2 = iPorteRealPersonCallback;
                if (iPorteRealPersonCallback2 != null) {
                    iPorteRealPersonCallback2.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.USER_CLOSE_WEB_ERROR, "");
                }
            }
        });
    }

    public final void openWeb(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.m com.mihoyo.platform.account.sdk.login.realperson.IPorteRealPersonCallback iPorteRealPersonCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "verifyType");
        openUrl(formatUrl(str), activity, iPorteRealPersonCallback);
    }

    public final void openWeb(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.m com.mihoyo.platform.account.sdk.login.realperson.IPorteRealPersonCallback iPorteRealPersonCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "actionType");
        openUrl(formatUrlNew(str, str2), activity, iPorteRealPersonCallback);
    }
}
