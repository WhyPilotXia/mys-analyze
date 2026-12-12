package com.mihoyo.platform.account.sdk.webview.js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class GetDeviceFpBridge extends com.mihoyo.platform.account.sdk.webview.js.BaseCallbackBridge {
    @Override // com.mihoyo.platform.account.sdk.webview.js.BaseBridge
    public void invoke(@D60.m android.webkit.WebView webView, @D60.m org.json.JSONObject jSONObject, @D60.m java.lang.String str) throws org.json.JSONException {
        callback(webView, str, 0, "", Ny.o0.M(new Ky.V[]{Ky.r0.a("device_fp", com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.getDeviceFp())}));
    }
}
