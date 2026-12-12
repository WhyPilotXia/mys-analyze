package com.mihoyo.platform.account.sdk.login.realperson.web;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RealPersonBridge extends com.mihoyo.platform.account.sdk.webview.js.BaseCallbackBridge {

    @D60.l
    private final android.content.Context context;

    public RealPersonBridge(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invoke$lambda$0(com.mihoyo.platform.account.sdk.login.realperson.web.RealPersonBridge realPersonBridge, android.webkit.WebView webView, java.lang.String str, com.alipay.face.api.ZIMResponse zIMResponse) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(realPersonBridge, "this$0");
        if (zIMResponse == null) {
            return true;
        }
        int i = ((com.dtf.face.api.DTResponse) zIMResponse).code;
        if (i == 1000) {
            com.mihoyo.platform.account.sdk.login.realperson.RealPersonTracking.INSTANCE.realPersonRPVerifySucceed();
            realPersonBridge.callback(webView, str, 0, "", Ny.o0.M(new Ky.V[]{Ky.r0.a("isRealPerson", java.lang.Boolean.TRUE)}));
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("real_person", "rp_verify", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", Mt.f.b)}));
            return true;
        }
        com.mihoyo.platform.account.sdk.login.realperson.RealPersonTracking.INSTANCE.realPersonRPVerifyFailed(java.lang.String.valueOf(i));
        realPersonBridge.callback(webView, str, 0, "", Ny.o0.M(new Ky.V[]{Ky.r0.a("isRealPerson", java.lang.Boolean.FALSE), Ky.r0.a("failReason", java.lang.Integer.valueOf(((com.dtf.face.api.DTResponse) zIMResponse).code)), Ky.r0.a("message", ((com.dtf.face.api.DTResponse) zIMResponse).reason)}));
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("real_person", "rp_verify", -1, java.lang.String.valueOf(((com.dtf.face.api.DTResponse) zIMResponse).code), Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", Mt.f.c), Ky.r0.a(Mt.a.e, java.lang.Integer.valueOf(((com.dtf.face.api.DTResponse) zIMResponse).code)), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, ((com.dtf.face.api.DTResponse) zIMResponse).reason)}));
        return true;
    }

    @Override // com.mihoyo.platform.account.sdk.webview.js.BaseBridge
    public void invoke(@D60.m final android.webkit.WebView webView, @D60.m org.json.JSONObject jSONObject, @D60.m final java.lang.String str) {
        java.lang.String strOptString = jSONObject != null ? jSONObject.optString("token") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        com.mihoyo.platform.account.sdk.login.realperson.RealPersonTracking.INSTANCE.realPersonCallRPSDK();
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("real_person", "rp_verify", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", "call"), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, strOptString)}));
        java.util.HashMap map = new java.util.HashMap();
        map.put("params_key_need_permission_toast", "true");
        map.put("params_key_need_permission_toast_duration", "10000");
        com.alipay.face.api.ZIMFacadeBuilder.create(this.context).verify(strOptString, false, map, new com.alipay.face.api.ZIMCallback() { // from class: com.mihoyo.platform.account.sdk.login.realperson.web.a
            public final boolean response(com.alipay.face.api.ZIMResponse zIMResponse) {
                return com.mihoyo.platform.account.sdk.login.realperson.web.RealPersonBridge.invoke$lambda$0(this.a, webView, str, zIMResponse);
            }
        });
    }
}
