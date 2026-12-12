package com.mihoyo.platform.account.sdk.login.realperson.web;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RealPersonClientBridge extends com.mihoyo.platform.account.sdk.webview.js.BaseCallbackBridge {

    @D60.l
    private final android.app.Activity activity;

    public RealPersonClientBridge(@D60.l android.app.Activity activity) {
        kotlin.jvm.internal.K.p(activity, "activity");
        this.activity = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(java.lang.String str, com.mihoyo.platform.account.sdk.login.realperson.web.RealPersonClientBridge realPersonClientBridge, java.lang.String str2, com.mihoyo.platform.account.sdk.login.realperson.web.RealPersonClientBridge$invoke$realPersonCallback$1 realPersonClientBridge$invoke$realPersonCallback$1, java.lang.String str3) {
        kotlin.jvm.internal.K.p(str, "$actionType");
        kotlin.jvm.internal.K.p(realPersonClientBridge, "this$0");
        kotlin.jvm.internal.K.p(str2, "$sceneType");
        kotlin.jvm.internal.K.p(realPersonClientBridge$invoke$realPersonCallback$1, "$realPersonCallback");
        kotlin.jvm.internal.K.p(str3, "$verifyType");
        if (str.length() > 0) {
            com.mihoyo.platform.account.sdk.login.realperson.web.RealPersonWebHelper.INSTANCE.openWeb(realPersonClientBridge.activity, str, str2, realPersonClientBridge$invoke$realPersonCallback$1);
        } else {
            com.mihoyo.platform.account.sdk.login.realperson.web.RealPersonWebHelper.INSTANCE.openWeb(realPersonClientBridge.activity, str3, realPersonClientBridge$invoke$realPersonCallback$1);
        }
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [com.mihoyo.platform.account.sdk.login.realperson.web.RealPersonClientBridge$invoke$realPersonCallback$1] */
    @Override // com.mihoyo.platform.account.sdk.webview.js.BaseBridge
    public void invoke(@D60.m final android.webkit.WebView webView, @D60.m org.json.JSONObject jSONObject, @D60.m final java.lang.String str) {
        java.lang.String strOptString = jSONObject != null ? jSONObject.optString("verify_type") : null;
        final java.lang.String str2 = strOptString == null ? "" : strOptString;
        java.lang.String strOptString2 = jSONObject != null ? jSONObject.optString("action_type") : null;
        final java.lang.String str3 = strOptString2 == null ? "" : strOptString2;
        java.lang.String strOptString3 = jSONObject != null ? jSONObject.optString("scene_type") : null;
        final java.lang.String str4 = strOptString3 == null ? "" : strOptString3;
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("real_person", "real_person_client_bridge", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", "call"), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, jSONObject != null ? jSONObject.toString() : null)}));
        final ?? r7 = new com.mihoyo.platform.account.sdk.login.realperson.IPorteRealPersonCallback() { // from class: com.mihoyo.platform.account.sdk.login.realperson.web.RealPersonClientBridge$invoke$realPersonCallback$1
            @Override // com.mihoyo.platform.account.sdk.login.realperson.IPorteRealPersonCallback
            public void onFailed(int i, @D60.l java.lang.String str5) throws org.json.JSONException {
                kotlin.jvm.internal.K.p(str5, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                this.this$0.callback(webView, str, -2, str5, null);
            }

            @Override // com.mihoyo.platform.account.sdk.login.realperson.IPorteRealPersonCallback
            public void onSkip() throws org.json.JSONException {
                this.this$0.callback(webView, str, -1, "", null);
            }

            @Override // com.mihoyo.platform.account.sdk.login.realperson.IPorteRealPersonCallback
            public void onSuccess(@D60.m java.lang.String str5, @D60.m java.lang.String str6) throws org.json.JSONException {
                this.this$0.callback(webView, str, 0, "", Ny.o0.M(new Ky.V[]{Ky.r0.a("action_type", str5), Ky.r0.a("action_ticket", str6)}));
            }
        };
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new java.lang.Runnable() { // from class: com.mihoyo.platform.account.sdk.login.realperson.web.b
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.account.sdk.login.realperson.web.RealPersonClientBridge.invoke$lambda$0(str3, this, str4, r7, str2);
            }
        });
    }
}
