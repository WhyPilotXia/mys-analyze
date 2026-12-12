package com.mihoyo.platform.account.sdk.webview.js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CloseBridge extends com.mihoyo.platform.account.sdk.webview.js.BaseCallbackBridge {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0() {
        com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper porteWebViewHelper = com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE;
        porteWebViewHelper.unRegisterJSBridge$passport_sdk_release();
        porteWebViewHelper.webCallClose$passport_sdk_release(true);
    }

    @Override // com.mihoyo.platform.account.sdk.webview.js.BaseBridge
    public void invoke(@D60.m android.webkit.WebView webView, @D60.m org.json.JSONObject jSONObject, @D60.m java.lang.String str) {
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new java.lang.Runnable() { // from class: com.mihoyo.platform.account.sdk.webview.js.c
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.account.sdk.webview.js.CloseBridge.invoke$lambda$0();
            }
        });
    }
}
