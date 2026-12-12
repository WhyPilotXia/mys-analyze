package vs;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d extends vs.AbstractC1765a {
    public static final int b = 0;

    @Override // vs.AbstractC1765a
    @D60.l
    public Au.b.a b(@D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams, @D60.l zu.e eVar) {
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, "jSJsonParamsBean");
        kotlin.jvm.internal.K.p(eVar, "method");
        if (eVar.d() && !Qq.e.a.k0()) {
            com.mihoyo.sora.web.core.bridge.WebViewJsCallbackBean webViewJsCallbackBean = new com.mihoyo.sora.web.core.bridge.WebViewJsCallbackBean(0, (java.util.Map) null, 3, (kotlin.jvm.internal.DefaultConstructorMarker) null);
            webViewJsCallbackBean.setRetcode(zu.g.NO_LOGIN.getCode());
            Gu.c.c(Gu.c.a, hVar.hostWebView(), jSParams.getCallback(), au.a.a.a().toJson(webViewJsCallbackBean), false, (Gu.a) null, 24, (java.lang.Object) null);
            return Au.b.a.a.a;
        }
        return Au.b.a.b.b.b();
    }
}
