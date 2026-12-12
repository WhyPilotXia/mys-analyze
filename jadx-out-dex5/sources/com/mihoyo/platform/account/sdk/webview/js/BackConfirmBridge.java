package com.mihoyo.platform.account.sdk.webview.js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class BackConfirmBridge extends com.mihoyo.platform.account.sdk.webview.js.BaseCallbackBridge {
    @Override // com.mihoyo.platform.account.sdk.webview.js.BaseBridge
    public void invoke(@D60.m android.webkit.WebView webView, @D60.m org.json.JSONObject jSONObject, @D60.m java.lang.String str) {
        java.lang.String strOptString = jSONObject != null ? jSONObject.optString("method") : null;
        com.mihoyo.platform.account.sdk.webview.js.PorteJsBridge.Companion companion = com.mihoyo.platform.account.sdk.webview.js.PorteJsBridge.Companion;
        if (strOptString == null) {
            strOptString = "";
        }
        companion.setBackConfirmMethod(strOptString);
    }
}
