package com.mihoyo.platform.account.sdk.webview.js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteJsBridge {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.webview.js.PorteJsBridge.Companion Companion = new com.mihoyo.platform.account.sdk.webview.js.PorteJsBridge.Companion(null);

    @D60.m
    private static java.lang.String backConfirmMethod = "";

    @D60.m
    private final android.app.Activity activity;
    private final boolean hasRealPersonClient;

    @D60.m
    private final android.webkit.WebView webView;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.m
        public final java.lang.String getBackConfirmMethod() {
            return com.mihoyo.platform.account.sdk.webview.js.PorteJsBridge.backConfirmMethod;
        }

        public final void setBackConfirmMethod(@D60.m java.lang.String str) {
            com.mihoyo.platform.account.sdk.webview.js.PorteJsBridge.backConfirmMethod = str;
        }

        private Companion() {
        }
    }

    public PorteJsBridge(@D60.m android.webkit.WebView webView, @D60.m android.app.Activity activity, boolean z) {
        this.webView = webView;
        this.activity = activity;
        this.hasRealPersonClient = z;
        if (activity == null || !z) {
            return;
        }
        com.mihoyo.platform.account.sdk.webview.js.JsFactory.INSTANCE.register(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_REAL_PERSON_CLIENT_BRIDGE_NAME, new com.mihoyo.platform.account.sdk.login.realperson.web.RealPersonClientBridge(activity));
    }

    private final java.lang.String getCallback(java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new org.json.JSONObject(str).optString(Mt.a.b);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportError(e.getMessage());
            return null;
        }
    }

    private final org.json.JSONObject getData(java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new org.json.JSONObject(str).optJSONObject("data");
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportError(e.getMessage());
            return null;
        }
    }

    public final void cleanUp() {
        if (this.hasRealPersonClient) {
            com.mihoyo.platform.account.sdk.webview.js.JsFactory.INSTANCE.remove(com.mihoyo.platform.account.sdk.webview.js.JSConst.JSBRIDGE_REAL_PERSON_CLIENT_BRIDGE_NAME);
        }
    }

    @D60.m
    public final android.app.Activity getActivity() {
        return this.activity;
    }

    @D60.m
    public final android.webkit.WebView getWebView() {
        return this.webView;
    }

    @android.webkit.JavascriptInterface
    public final void postMessage(@D60.m java.lang.String str) {
        com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.i("js bridge post message : " + str);
        com.mihoyo.platform.account.sdk.webview.js.BaseBridge baseBridgeCreate = com.mihoyo.platform.account.sdk.webview.js.JsFactory.INSTANCE.create(str);
        if (baseBridgeCreate != null) {
            baseBridgeCreate.invoke(this.webView, getData(str), getCallback(str));
        }
    }

    public /* synthetic */ PorteJsBridge(android.webkit.WebView webView, android.app.Activity activity, boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(webView, activity, (i & 4) != 0 ? true : z);
    }
}
