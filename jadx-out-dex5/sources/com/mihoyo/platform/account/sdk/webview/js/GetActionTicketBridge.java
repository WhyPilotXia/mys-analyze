package com.mihoyo.platform.account.sdk.webview.js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class GetActionTicketBridge extends com.mihoyo.platform.account.sdk.webview.js.BaseCallbackBridge {

    /* renamed from: com.mihoyo.platform.account.sdk.webview.js.GetActionTicketBridge$invoke$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<org.json.JSONObject, Ky.N0> {
        final /* synthetic */ java.lang.String $callbackName;
        final /* synthetic */ android.webkit.WebView $webView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(android.webkit.WebView webView, java.lang.String str) {
            super(1);
            this.$webView = webView;
            this.$callbackName = str;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) throws org.json.JSONException {
            invoke((org.json.JSONObject) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l org.json.JSONObject jSONObject) throws org.json.JSONException {
            kotlin.jvm.internal.K.p(jSONObject, "actionData");
            com.mihoyo.platform.account.sdk.webview.js.GetActionTicketBridge.this.callback(this.$webView, this.$callbackName, 0, "", com.mihoyo.platform.utilities.JsonHelper.INSTANCE.toMaps(jSONObject.toString()));
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.webview.js.GetActionTicketBridge$invoke$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> {
        final /* synthetic */ java.lang.String $callbackName;
        final /* synthetic */ android.webkit.WebView $webView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(android.webkit.WebView webView, java.lang.String str) {
            super(2);
            this.$webView = webView;
            this.$callbackName = str;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) throws org.json.JSONException {
            invoke(((java.lang.Number) obj).intValue(), (java.lang.String) obj2);
            return Ky.N0.a;
        }

        public final void invoke(int i, @D60.l java.lang.String str) throws org.json.JSONException {
            kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
            com.mihoyo.platform.account.sdk.webview.js.GetActionTicketBridge.this.callback(this.$webView, this.$callbackName, i, str, null);
        }
    }

    @Override // com.mihoyo.platform.account.sdk.webview.js.BaseBridge
    public void invoke(@D60.m android.webkit.WebView webView, @D60.m org.json.JSONObject jSONObject, @D60.m java.lang.String str) throws org.json.JSONException {
        java.lang.String string = null;
        java.lang.String strOptString = jSONObject != null ? jSONObject.optString("actionType") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        if (jSONObject != null && jSONObject.has("sceneType")) {
            string = jSONObject.getString("sceneType");
        }
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.actionTicket(strOptString, string, new com.mihoyo.platform.account.sdk.webview.js.GetActionTicketBridge.AnonymousClass1(webView, str), new com.mihoyo.platform.account.sdk.webview.js.GetActionTicketBridge.AnonymousClass2(webView, str));
    }
}
