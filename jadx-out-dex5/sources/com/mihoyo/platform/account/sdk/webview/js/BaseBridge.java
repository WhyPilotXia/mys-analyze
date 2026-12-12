package com.mihoyo.platform.account.sdk.webview.js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface BaseBridge extends java.lang.Cloneable {

    public static final class DefaultImpls {
        @D60.l
        public static com.mihoyo.platform.account.sdk.webview.js.BaseBridge clone(@D60.l com.mihoyo.platform.account.sdk.webview.js.BaseBridge baseBridge) throws java.lang.CloneNotSupportedException {
            java.lang.Object objClone = super.clone();
            kotlin.jvm.internal.K.n(objClone, "null cannot be cast to non-null type com.mihoyo.platform.account.sdk.webview.js.BaseBridge");
            return (com.mihoyo.platform.account.sdk.webview.js.BaseBridge) objClone;
        }
    }

    @D60.l
    com.mihoyo.platform.account.sdk.webview.js.BaseBridge clone() throws java.lang.CloneNotSupportedException;

    void invoke(@D60.m android.webkit.WebView webView, @D60.m org.json.JSONObject jSONObject, @D60.m java.lang.String str);
}
