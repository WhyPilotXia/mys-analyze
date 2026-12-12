package com.mihoyo.platform.account.sdk.login.tap.web;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class TapBindJSBridge extends com.mihoyo.platform.account.sdk.webview.js.BaseCallbackBridge {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(kotlin.jvm.internal.k0.f fVar) {
        kotlin.jvm.internal.K.p(fVar, "$code");
        int i = fVar.a;
        if (i == 0) {
            com.mihoyo.platform.account.sdk.login.tap.web.TapBindWebHelper.INSTANCE.callbackSuccess();
        } else {
            com.mihoyo.platform.account.sdk.login.tap.web.TapBindWebHelper.INSTANCE.callbackFailed(i);
        }
        com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.webCallClose$passport_sdk_release$default(com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE, false, 1, null);
    }

    @Override // com.mihoyo.platform.account.sdk.webview.js.BaseBridge
    public void invoke(@D60.m android.webkit.WebView webView, @D60.m org.json.JSONObject jSONObject, @D60.m java.lang.String str) {
        final kotlin.jvm.internal.k0.f fVar = new kotlin.jvm.internal.k0.f();
        fVar.a = -1;
        java.lang.String strOptString = jSONObject != null ? jSONObject.optString("retcode") : null;
        if (strOptString != null && strOptString.length() != 0) {
            java.lang.Integer numP1 = JA.J.p1(strOptString);
            fVar.a = numP1 != null ? numP1.intValue() : -1;
        }
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new java.lang.Runnable() { // from class: Ss.a
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.account.sdk.login.tap.web.TapBindJSBridge.invoke$lambda$0(fVar);
            }
        });
    }
}
