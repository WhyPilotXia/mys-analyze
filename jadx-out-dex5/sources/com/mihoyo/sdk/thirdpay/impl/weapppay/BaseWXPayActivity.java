package com.mihoyo.sdk.thirdpay.impl.weapppay;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class BaseWXPayActivity extends android.app.Activity implements com.tencent.mm.opensdk.openapi.IWXAPIEventHandler {

    @D60.m
    private com.tencent.mm.opensdk.openapi.IWXAPI api;

    public void doOnReq(@D60.l com.tencent.mm.opensdk.modelbase.BaseReq baseReq) {
        kotlin.jvm.internal.K.p(baseReq, "req");
    }

    public void doOnResp(@D60.l com.tencent.mm.opensdk.modelbase.BaseResp baseResp) {
        kotlin.jvm.internal.K.p(baseResp, "req");
    }

    @Override // android.app.Activity
    public void onCreate(@D60.m android.os.Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.opensdk.openapi.IWXAPI iwxapiCreateWXAPI = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(this, Vt.g.h.a());
        this.api = iwxapiCreateWXAPI;
        if (iwxapiCreateWXAPI == null) {
            return;
        }
        iwxapiCreateWXAPI.handleIntent(getIntent(), this);
    }

    @Override // android.app.Activity
    public void onNewIntent(@D60.l android.content.Intent intent) {
        kotlin.jvm.internal.K.p(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        com.tencent.mm.opensdk.openapi.IWXAPI iwxapi = this.api;
        if (iwxapi == null) {
            return;
        }
        iwxapi.handleIntent(intent, this);
    }

    public void onReq(@D60.l com.tencent.mm.opensdk.modelbase.BaseReq baseReq) {
        kotlin.jvm.internal.K.p(baseReq, "req");
        doOnReq(baseReq);
    }

    public void onResp(@D60.l com.tencent.mm.opensdk.modelbase.BaseResp baseResp) {
        kotlin.jvm.internal.K.p(baseResp, "resp");
        doOnResp(baseResp);
        Vt.g gVarB = Vt.g.h.b();
        if (gVarB != null) {
            gVarB.n(baseResp);
        }
        overridePendingTransition(0, 0);
        finish();
    }
}
