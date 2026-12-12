package com.mihoyo.sdk.payplatform.login;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class WXLoginActivity extends android.app.Activity implements com.tencent.mm.opensdk.openapi.IWXAPIEventHandler {
    private com.tencent.mm.opensdk.openapi.IWXAPI api;

    @Override // android.app.Activity
    public void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        this.api = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(this, Lt.g.b().c());
        this.api.handleIntent(getIntent(), this);
    }

    @Override // android.app.Activity
    public void onNewIntent(android.content.Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.api.handleIntent(intent, this);
    }

    public void onReq(com.tencent.mm.opensdk.modelbase.BaseReq baseReq) {
    }

    public void onResp(com.tencent.mm.opensdk.modelbase.BaseResp baseResp) throws org.json.JSONException {
        if (baseResp.getType() == 1 && baseResp.errCode == 0) {
            com.tencent.mm.opensdk.modelmsg.SendAuth.Resp resp = (com.tencent.mm.opensdk.modelmsg.SendAuth.Resp) baseResp;
            try {
                org.json.JSONObject jSONObject = new org.json.JSONObject();
                jSONObject.put(Mt.a.e, resp.code);
                Ot.a.c().d(baseResp.errCode, baseResp.errStr, jSONObject);
            } catch (java.lang.Exception e) {
                Lt.e.c("wx login activity onResp error:" + e.getMessage());
                Ot.a.c().d(-1, "wx login activity onResp error:" + e.getMessage(), null);
            }
        } else {
            Ot.a.c().d(-1, "wx login activity failed:" + baseResp.errCode, null);
        }
        finish();
    }
}
