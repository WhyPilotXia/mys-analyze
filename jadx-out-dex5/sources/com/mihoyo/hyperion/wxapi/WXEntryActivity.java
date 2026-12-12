package com.mihoyo.hyperion.wxapi;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class WXEntryActivity extends com.mihoyo.sdk.payplatform.login.WXLoginActivity {
    @Override // com.mihoyo.sdk.payplatform.login.WXLoginActivity
    public void onResp(com.tencent.mm.opensdk.modelbase.BaseResp resp) throws org.json.JSONException {
        if (resp.getType() != 2) {
            super.onResp(resp);
        } else {
            su.b.a.e(resp);
            finish();
        }
    }
}
