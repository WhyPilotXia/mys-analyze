package com.mihoyo.platform.account.sdk.webview.js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ToWebviewBridge extends com.mihoyo.platform.account.sdk.webview.js.BaseCallbackBridge {

    @D60.l
    private final android.content.Context context;

    public ToWebviewBridge(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(com.mihoyo.platform.account.sdk.webview.js.ToWebviewBridge toWebviewBridge, java.lang.String str) {
        kotlin.jvm.internal.K.p(toWebviewBridge, "this$0");
        com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.openMultiWebView(toWebviewBridge.context, str);
    }

    @Override // com.mihoyo.platform.account.sdk.webview.js.BaseBridge
    public void invoke(@D60.m android.webkit.WebView webView, @D60.m org.json.JSONObject jSONObject, @D60.m java.lang.String str) {
        final java.lang.String strOptString = jSONObject != null ? jSONObject.optString("url") : null;
        if (strOptString == null || strOptString.length() == 0) {
            return;
        }
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new java.lang.Runnable() { // from class: com.mihoyo.platform.account.sdk.webview.js.h
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.account.sdk.webview.js.ToWebviewBridge.invoke$lambda$0(this.a, strOptString);
            }
        });
    }
}
