package com.mihoyo.platform.account.sdk.webview.js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class JsFactory {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.webview.js.JsFactory INSTANCE = new com.mihoyo.platform.account.sdk.webview.js.JsFactory();

    @D60.l
    private static final java.util.Map<java.lang.String, com.mihoyo.platform.account.sdk.webview.js.BaseBridge> cacheBridge = new java.util.LinkedHashMap();

    @D60.l
    private static final java.util.Map<java.lang.String, com.mihoyo.platform.account.sdk.webview.js.BaseBridge> globalBridge;

    static {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        globalBridge = linkedHashMap;
        linkedHashMap.put("getHTTPRequestHeaders", new com.mihoyo.platform.account.sdk.webview.js.GetHttpHeaderBridge());
    }

    private JsFactory() {
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.webview.js.BaseBridge create(@D60.m java.lang.String str) {
        java.lang.String strOptString;
        java.util.Map<java.lang.String, com.mihoyo.platform.account.sdk.webview.js.BaseBridge> map;
        if (android.text.TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            strOptString = new org.json.JSONObject(str).optString("type");
            map = globalBridge;
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportError(e.getMessage());
        }
        if (map.containsKey(strOptString)) {
            return map.get(strOptString);
        }
        java.util.Map<java.lang.String, com.mihoyo.platform.account.sdk.webview.js.BaseBridge> map2 = cacheBridge;
        if (map2.containsKey(strOptString)) {
            return map2.get(strOptString);
        }
        return null;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.webview.js.BaseBridge get(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "name");
        return cacheBridge.get(str);
    }

    @D60.l
    public final java.util.Map<java.lang.String, com.mihoyo.platform.account.sdk.webview.js.BaseBridge> getCacheBridge$passport_sdk_release() {
        return cacheBridge;
    }

    @D60.l
    public final java.util.Map<java.lang.String, com.mihoyo.platform.account.sdk.webview.js.BaseBridge> getGlobalBridge$passport_sdk_release() {
        return globalBridge;
    }

    public final void register(@D60.l java.lang.String str, @D60.l com.mihoyo.platform.account.sdk.webview.js.BaseBridge baseBridge) {
        kotlin.jvm.internal.K.p(str, "name");
        kotlin.jvm.internal.K.p(baseBridge, "bridge");
        cacheBridge.put(str, baseBridge);
    }

    public final void remove(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "name");
        cacheBridge.remove(str);
    }
}
