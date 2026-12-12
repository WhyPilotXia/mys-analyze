package com.mihoyo.platform.account.sdk.webview.js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CheckMethodSupportBridge extends com.mihoyo.platform.account.sdk.webview.js.BaseCallbackBridge {
    @Override // com.mihoyo.platform.account.sdk.webview.js.BaseBridge
    public void invoke(@D60.m android.webkit.WebView webView, @D60.m org.json.JSONObject jSONObject, @D60.m java.lang.String str) throws org.json.JSONException {
        java.lang.String strOptString = jSONObject != null ? jSONObject.optString("method") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        com.mihoyo.platform.account.sdk.webview.js.JsFactory jsFactory = com.mihoyo.platform.account.sdk.webview.js.JsFactory.INSTANCE;
        if (jsFactory.getCacheBridge$passport_sdk_release().keySet().contains(strOptString) || jsFactory.getGlobalBridge$passport_sdk_release().keySet().contains(strOptString)) {
            callback(webView, str, 0, "", null);
        } else {
            callback(webView, str, -1, "", null);
        }
    }
}
