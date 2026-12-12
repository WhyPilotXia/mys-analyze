package com.mihoyo.platform.account.sdk.login.realperson.web;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class GetRealPersonMetaInfoBridge extends com.mihoyo.platform.account.sdk.webview.js.BaseCallbackBridge {

    @D60.l
    private final android.content.Context context;

    public GetRealPersonMetaInfoBridge(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        this.context = context;
    }

    @Override // com.mihoyo.platform.account.sdk.webview.js.BaseBridge
    public void invoke(@D60.m android.webkit.WebView webView, @D60.m org.json.JSONObject jSONObject, @D60.m java.lang.String str) throws org.json.JSONException {
        com.alipay.face.api.ZIMFacade.install(this.context);
        com.alipay.face.api.ZIMFacade.installIPv6(this.context);
        callback(webView, str, 0, "", Ny.o0.M(new Ky.V[]{Ky.r0.a("metaInfo", com.alipay.face.api.ZIMFacade.getMetaInfos(this.context))}));
    }
}
