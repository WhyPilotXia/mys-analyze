package com.mihoyo.platform.account.sdk.login.tap.web;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class TapBindWebHelper {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.login.tap.web.TapBindWebHelper INSTANCE = new com.mihoyo.platform.account.sdk.login.tap.web.TapBindWebHelper();

    @D60.l
    private static final java.lang.String JSBRIDGE_TAP_BIND_PHONE = "bindThirdCallback";

    @D60.m
    private static com.mihoyo.platform.account.sdk.login.tap.web.ITapBindWebCallback tapBindCallback;

    private TapBindWebHelper() {
    }

    private final java.lang.String getUrl(java.lang.String str) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        sb.append(porteInfo.getWebPlatBaseUrl$passport_sdk_release());
        sb.append("?action_ticket=");
        sb.append(str);
        sb.append("&client_type=");
        sb.append(porteInfo.getClientType());
        sb.append("&game_biz=");
        sb.append(porteInfo.getGameBiz());
        sb.append("&app_id=");
        sb.append(porteInfo.getAppId());
        sb.append("&app_version=");
        sb.append(porteInfo.getAppVersion());
        sb.append("#/bind/third");
        return sb.toString();
    }

    public final void callbackFailed(int i) {
        com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.unRegisterJSBridge$passport_sdk_release();
        com.mihoyo.platform.account.sdk.login.tap.web.ITapBindWebCallback iTapBindWebCallback = tapBindCallback;
        if (iTapBindWebCallback != null) {
            iTapBindWebCallback.onFailed(i);
        }
        tapBindCallback = null;
    }

    public final void callbackSuccess() {
        com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.unRegisterJSBridge$passport_sdk_release();
        com.mihoyo.platform.account.sdk.login.tap.web.ITapBindWebCallback iTapBindWebCallback = tapBindCallback;
        if (iTapBindWebCallback != null) {
            iTapBindWebCallback.onSuccess();
        }
        tapBindCallback = null;
    }

    public final void openWeb(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.l com.mihoyo.platform.account.sdk.login.tap.web.ITapBindWebCallback iTapBindWebCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "ticket");
        kotlin.jvm.internal.K.p(iTapBindWebCallback, Mt.a.b);
        lz.o<android.content.Context, java.lang.String, java.lang.Boolean, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener, Ky.N0> webHandler$passport_sdk_release = com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper.INSTANCE.getWebHandler$passport_sdk_release();
        if (webHandler$passport_sdk_release == null) {
            return;
        }
        tapBindCallback = iTapBindWebCallback;
        com.mihoyo.platform.account.sdk.webview.js.JsFactory.INSTANCE.register(JSBRIDGE_TAP_BIND_PHONE, new com.mihoyo.platform.account.sdk.login.tap.web.TapBindJSBridge());
        webHandler$passport_sdk_release.invoke(activity, getUrl(str), java.lang.Boolean.TRUE, new com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener() { // from class: com.mihoyo.platform.account.sdk.login.tap.web.TapBindWebHelper.openWeb.1
            @Override // com.mihoyo.platform.account.sdk.ui.DefaultWebEventListener, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener
            public void onCloseButtonClick() {
                super.onCloseButtonClick();
                com.mihoyo.platform.account.sdk.login.tap.web.ITapBindWebCallback iTapBindWebCallback2 = com.mihoyo.platform.account.sdk.login.tap.web.TapBindWebHelper.tapBindCallback;
                if (iTapBindWebCallback2 != null) {
                    iTapBindWebCallback2.onCancel(com.mihoyo.platform.account.sdk.login.tap.PorteTapLoginErrorCode.TAP_BIND_WEB_CANCEL);
                }
                com.mihoyo.platform.account.sdk.login.tap.web.TapLoginReport.INSTANCE.reportTapLoginCloseBindWeb();
                com.mihoyo.platform.account.sdk.webview.js.JsFactory.INSTANCE.remove(com.mihoyo.platform.account.sdk.login.tap.web.TapBindWebHelper.JSBRIDGE_TAP_BIND_PHONE);
                com.mihoyo.platform.account.sdk.login.tap.web.TapBindWebHelper tapBindWebHelper = com.mihoyo.platform.account.sdk.login.tap.web.TapBindWebHelper.INSTANCE;
                com.mihoyo.platform.account.sdk.login.tap.web.TapBindWebHelper.tapBindCallback = null;
            }
        });
        com.mihoyo.platform.account.sdk.login.tap.web.TapLoginReport.INSTANCE.reportTapLoginOpenBindWeb();
    }
}
