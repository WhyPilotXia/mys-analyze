package com.mihoyo.platform.account.sdk.webview.js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class VerifyCallbackBridge extends com.mihoyo.platform.account.sdk.webview.js.BaseCallbackBridge {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.webview.js.VerifyCallbackBridge.Companion Companion = new com.mihoyo.platform.account.sdk.webview.js.VerifyCallbackBridge.Companion(null);

    @D60.m
    private static com.mihoyo.platform.account.sdk.webview.js.VerifyCallbackBridge.IWebVerifyCallback webVerifyCallback;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void registerCallback(@D60.l com.mihoyo.platform.account.sdk.webview.js.VerifyCallbackBridge.IWebVerifyCallback iWebVerifyCallback) {
            kotlin.jvm.internal.K.p(iWebVerifyCallback, Mt.a.b);
            com.mihoyo.platform.account.sdk.webview.js.VerifyCallbackBridge.webVerifyCallback = iWebVerifyCallback;
        }

        private Companion() {
        }
    }

    public interface IWebVerifyCallback {
        void onFailed(int i, @D60.l java.lang.String str);

        void onSuccess();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(kotlin.jvm.internal.k0.f fVar, java.lang.String str) {
        kotlin.jvm.internal.K.p(fVar, "$code");
        int i = fVar.a;
        if (i == 0) {
            com.mihoyo.platform.account.sdk.webview.js.VerifyCallbackBridge.IWebVerifyCallback iWebVerifyCallback = webVerifyCallback;
            if (iWebVerifyCallback != null) {
                iWebVerifyCallback.onSuccess();
            }
            webVerifyCallback = null;
        } else {
            com.mihoyo.platform.account.sdk.webview.js.VerifyCallbackBridge.IWebVerifyCallback iWebVerifyCallback2 = webVerifyCallback;
            if (iWebVerifyCallback2 != null) {
                if (str == null) {
                    str = "";
                }
                iWebVerifyCallback2.onFailed(i, str);
            }
            webVerifyCallback = null;
            com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.unRegisterJSBridge$passport_sdk_release();
        }
        com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.webCallClose$passport_sdk_release$default(com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE, false, 1, null);
    }

    @Override // com.mihoyo.platform.account.sdk.webview.js.BaseBridge
    public void invoke(@D60.m android.webkit.WebView webView, @D60.m org.json.JSONObject jSONObject, @D60.m java.lang.String str) {
        final kotlin.jvm.internal.k0.f fVar = new kotlin.jvm.internal.k0.f();
        fVar.a = -1;
        java.lang.String strOptString = jSONObject != null ? jSONObject.optString("retcode") : null;
        final java.lang.String strOptString2 = jSONObject != null ? jSONObject.optString("message") : null;
        if (strOptString != null && strOptString.length() != 0) {
            java.lang.Integer numP1 = JA.J.p1(strOptString);
            fVar.a = numP1 != null ? numP1.intValue() : -1;
        }
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new java.lang.Runnable() { // from class: com.mihoyo.platform.account.sdk.webview.js.i
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.account.sdk.webview.js.VerifyCallbackBridge.invoke$lambda$0(fVar, strOptString2);
            }
        });
    }
}
