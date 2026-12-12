package com.mihoyo.platform.account.sdk.webview.js;

@kotlin.jvm.internal.r0({"SMAP\nBaseCallbackBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCallbackBridge.kt\ncom/mihoyo/platform/account/sdk/webview/js/BaseCallbackBridge\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,72:1\n1855#2,2:73\n*S KotlinDebug\n*F\n+ 1 BaseCallbackBridge.kt\ncom/mihoyo/platform/account/sdk/webview/js/BaseCallbackBridge\n*L\n30#1:73,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class BaseCallbackBridge implements com.mihoyo.platform.account.sdk.webview.js.BaseBridge {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void callback$lambda$1$lambda$0(java.lang.String str, org.json.JSONObject jSONObject, android.webkit.WebView webView) {
        kotlin.jvm.internal.K.p(jSONObject, "$json");
        kotlin.jvm.internal.K.p(webView, "$it");
        java.lang.String str2 = str + '(' + jSONObject + ')';
        com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.d("callback script：" + str2);
        webView.evaluateJavascript(str2, null);
    }

    private final org.json.JSONObject checkData(java.util.Map<java.lang.String, ? extends java.lang.Object> map) throws org.json.JSONException {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        if (map != null) {
            for (java.lang.String str : map.keySet()) {
                if (map.get(str) == null) {
                    jSONObject.put(str, "");
                } else {
                    jSONObject.put(str, map.get(str));
                }
            }
        }
        return jSONObject;
    }

    private final java.lang.String parseHost(java.lang.String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        try {
            java.lang.String host = new java.net.URI(str).getHost();
            kotlin.jvm.internal.K.o(host, "uri.host");
            java.util.Locale locale = java.util.Locale.ROOT;
            kotlin.jvm.internal.K.o(locale, R60.c.W1);
            java.lang.String lowerCase = host.toLowerCase(locale);
            kotlin.jvm.internal.K.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            return lowerCase;
        } catch (java.lang.Exception unused) {
            return "";
        }
    }

    public final void callback(@D60.m final android.webkit.WebView webView, @D60.m final java.lang.String str, int i, @D60.m java.lang.String str2, @D60.m java.util.Map<java.lang.String, ? extends java.lang.Object> map) throws org.json.JSONException {
        final org.json.JSONObject jSONObject = new org.json.JSONObject();
        jSONObject.put("retcode", i);
        if (str2 == null || str2.length() == 0) {
            str2 = "";
        }
        jSONObject.put("message", str2);
        jSONObject.put("data", checkData(map));
        if (webView != null) {
            webView.post(new java.lang.Runnable() { // from class: com.mihoyo.platform.account.sdk.webview.js.a
                @Override // java.lang.Runnable
                public final void run() {
                    com.mihoyo.platform.account.sdk.webview.js.BaseCallbackBridge.callback$lambda$1$lambda$0(str, jSONObject, webView);
                }
            });
        }
    }

    @Override // com.mihoyo.platform.account.sdk.webview.js.BaseBridge
    @D60.l
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public com.mihoyo.platform.account.sdk.webview.js.BaseBridge m39clone() throws java.lang.CloneNotSupportedException {
        return com.mihoyo.platform.account.sdk.webview.js.BaseBridge.DefaultImpls.clone(this);
    }

    public final void jsReport(@D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.String str4) {
        kotlin.jvm.internal.K.p(str, "type");
        java.lang.String host = parseHost(str2);
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("webview", str, Ny.o0.M(new Ky.V[]{Ky.r0.a("event", "js_report"), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, str4), Ky.r0.a("tk_message", parseHost(str3) + " -> " + host)}));
    }
}
