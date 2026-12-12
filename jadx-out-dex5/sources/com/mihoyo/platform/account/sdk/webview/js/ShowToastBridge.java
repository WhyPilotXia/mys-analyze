package com.mihoyo.platform.account.sdk.webview.js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ShowToastBridge extends com.mihoyo.platform.account.sdk.webview.js.BaseCallbackBridge {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(java.lang.String str) {
        com.mihoyo.platform.account.sdk.utils.ToastUtils.INSTANCE.show(str);
    }

    @Override // com.mihoyo.platform.account.sdk.webview.js.BaseBridge
    public void invoke(@D60.m android.webkit.WebView webView, @D60.m org.json.JSONObject jSONObject, @D60.m java.lang.String str) {
        final java.lang.String strOptString = jSONObject != null ? jSONObject.optString(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG) : null;
        if (strOptString == null || strOptString.length() == 0) {
            return;
        }
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new java.lang.Runnable() { // from class: com.mihoyo.platform.account.sdk.webview.js.g
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.account.sdk.webview.js.ShowToastBridge.invoke$lambda$0(strOptString);
            }
        });
    }
}
