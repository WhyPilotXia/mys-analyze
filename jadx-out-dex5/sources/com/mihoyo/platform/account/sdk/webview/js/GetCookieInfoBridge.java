package com.mihoyo.platform.account.sdk.webview.js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class GetCookieInfoBridge extends com.mihoyo.platform.account.sdk.webview.js.BaseCallbackBridge {
    @Override // com.mihoyo.platform.account.sdk.webview.js.BaseBridge
    public void invoke(@D60.m android.webkit.WebView webView, @D60.m org.json.JSONObject jSONObject, @D60.m java.lang.String str) throws org.json.JSONException {
        com.mihoyo.platform.account.sdk.bean.Account loggedAccount$passport_sdk_release = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE.getLoggedAccount$passport_sdk_release();
        if (loggedAccount$passport_sdk_release == null) {
            callback(webView, str, -1, "", null);
        } else {
            callback(webView, str, 0, "", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID, loggedAccount$passport_sdk_release.getAid()), Ky.r0.a(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID, loggedAccount$passport_sdk_release.getMid()), Ky.r0.a("accountName", loggedAccount$passport_sdk_release.getAccountName()), Ky.r0.a("areaCode", loggedAccount$passport_sdk_release.getAreaCode()), Ky.r0.a("mobile", loggedAccount$passport_sdk_release.getMobile()), Ky.r0.a(e60.C0802s.f0, loggedAccount$passport_sdk_release.getEmail()), Ky.r0.a("tokenStr", loggedAccount$passport_sdk_release.getTokenStr()), Ky.r0.a("tokenType", java.lang.Integer.valueOf(loggedAccount$passport_sdk_release.getTokenType()))}));
        }
    }
}
