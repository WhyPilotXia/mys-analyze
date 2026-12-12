package com.mihoyo.platform.account.sdk.login.realperson.web;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class GetRealnameInfoBridge extends com.mihoyo.platform.account.sdk.webview.js.BaseCallbackBridge {
    @Override // com.mihoyo.platform.account.sdk.webview.js.BaseBridge
    public void invoke(@D60.m final android.webkit.WebView webView, @D60.m org.json.JSONObject jSONObject, @D60.m final java.lang.String str) {
        com.mihoyo.platform.account.sdk.login.realperson.RealPersonManager.INSTANCE.getUserRealnameInfo(new com.mihoyo.platform.account.sdk.login.realperson.IGetRealnameInfoCallback() { // from class: com.mihoyo.platform.account.sdk.login.realperson.web.GetRealnameInfoBridge.invoke.1
            @Override // com.mihoyo.platform.account.sdk.login.realperson.IGetRealnameInfoCallback
            public void onFailed(int i, @D60.l java.lang.String str2) throws org.json.JSONException {
                kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                com.mihoyo.platform.account.sdk.login.realperson.web.GetRealnameInfoBridge.this.callback(webView, str, i, str2, null);
            }

            @Override // com.mihoyo.platform.account.sdk.login.realperson.IGetRealnameInfoCallback
            public void onSuccess(@D60.m com.mihoyo.platform.account.sdk.login.realperson.RealnameInfoEntity realnameInfoEntity) throws org.json.JSONException {
                com.mihoyo.platform.account.sdk.login.realperson.web.GetRealnameInfoBridge.this.callback(webView, str, 0, "", Ny.o0.M(new Ky.V[]{Ky.r0.a("identity_card", realnameInfoEntity != null ? realnameInfoEntity.getIdentityCard() : null), Ky.r0.a("name", realnameInfoEntity != null ? realnameInfoEntity.getName() : null), Ky.r0.a("realname_status", realnameInfoEntity != null ? java.lang.Integer.valueOf(realnameInfoEntity.getRealnameStatus()) : null), Ky.r0.a("realp_status", realnameInfoEntity != null ? java.lang.Integer.valueOf(realnameInfoEntity.getRealpStatus()) : null), Ky.r0.a("realname_modified", realnameInfoEntity != null ? java.lang.Boolean.valueOf(realnameInfoEntity.getRealnameModified()) : null)}));
            }
        });
    }
}
