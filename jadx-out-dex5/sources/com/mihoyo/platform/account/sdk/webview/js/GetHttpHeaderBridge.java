package com.mihoyo.platform.account.sdk.webview.js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class GetHttpHeaderBridge extends com.mihoyo.platform.account.sdk.webview.js.BaseCallbackBridge {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(com.mihoyo.platform.account.sdk.webview.js.GetHttpHeaderBridge getHttpHeaderBridge, android.webkit.WebView webView, java.lang.String str) {
        kotlin.jvm.internal.K.p(getHttpHeaderBridge, "this$0");
        getHttpHeaderBridge.jsReport("GetHttpHeaderBridge", webView != null ? webView.getUrl() : null, webView != null ? webView.getOriginalUrl() : null, str);
    }

    @Override // com.mihoyo.platform.account.sdk.webview.js.BaseBridge
    public void invoke(@D60.m final android.webkit.WebView webView, @D60.m org.json.JSONObject jSONObject, @D60.m final java.lang.String str) throws org.json.JSONException {
        java.util.Map<java.lang.String, ? extends java.lang.Object> mapJ0 = Ny.o0.J0(com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.getHeader());
        mapJ0.put("Content-Type", "application/json");
        callback(webView, str, 0, "", mapJ0);
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new java.lang.Runnable() { // from class: com.mihoyo.platform.account.sdk.webview.js.e
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.account.sdk.webview.js.GetHttpHeaderBridge.invoke$lambda$0(this.a, webView, str);
            }
        });
    }
}
