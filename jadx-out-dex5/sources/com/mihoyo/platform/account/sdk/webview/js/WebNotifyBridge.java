package com.mihoyo.platform.account.sdk.webview.js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class WebNotifyBridge extends com.mihoyo.platform.account.sdk.webview.js.BaseCallbackBridge {

    @D60.l
    private final com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback callback;

    public WebNotifyBridge(@D60.l com.mihoyo.platform.account.sdk.webview.js.IWebNotifyCallback iWebNotifyCallback) {
        kotlin.jvm.internal.K.p(iWebNotifyCallback, Mt.a.b);
        this.callback = iWebNotifyCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(com.mihoyo.platform.account.sdk.webview.js.WebNotifyBridge webNotifyBridge, com.mihoyo.platform.account.sdk.webview.js.WebNotifyData webNotifyData) {
        kotlin.jvm.internal.K.p(webNotifyBridge, "this$0");
        kotlin.jvm.internal.K.p(webNotifyData, "$notifyData");
        webNotifyBridge.callback.onNotify(webNotifyData);
    }

    @Override // com.mihoyo.platform.account.sdk.webview.js.BaseBridge
    public void invoke(@D60.m android.webkit.WebView webView, @D60.m org.json.JSONObject jSONObject, @D60.m java.lang.String str) {
        java.lang.Integer numP1;
        java.lang.String strOptString = jSONObject != null ? jSONObject.optString("type") : null;
        java.lang.String strOptString2 = jSONObject != null ? jSONObject.optString("retcode") : null;
        java.lang.String strOptString3 = jSONObject != null ? jSONObject.optString("message") : null;
        java.lang.String strOptString4 = jSONObject != null ? jSONObject.optString("scene") : null;
        java.lang.String strOptString5 = jSONObject != null ? jSONObject.optString("action_type") : null;
        java.lang.String strOptString6 = jSONObject != null ? jSONObject.optString("action_ticket") : null;
        java.lang.String strOptString7 = jSONObject != null ? jSONObject.optString("data") : null;
        int iIntValue = -1;
        if (strOptString2 != null && strOptString2.length() != 0 && (numP1 = JA.J.p1(strOptString2)) != null) {
            iIntValue = numP1.intValue();
        }
        final com.mihoyo.platform.account.sdk.webview.js.WebNotifyData webNotifyData = new com.mihoyo.platform.account.sdk.webview.js.WebNotifyData(strOptString, iIntValue, strOptString3, strOptString4, strOptString5, strOptString6, strOptString7);
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new java.lang.Runnable() { // from class: com.mihoyo.platform.account.sdk.webview.js.j
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.account.sdk.webview.js.WebNotifyBridge.invoke$lambda$0(this.a, webNotifyData);
            }
        });
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("webview", "js_call_notify", Ny.o0.M(new Ky.V[]{Ky.r0.a("data", webNotifyData.toString())}));
    }
}
