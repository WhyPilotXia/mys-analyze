package ws;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nGetHttpRequestHeadersMethodImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetHttpRequestHeadersMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/GetHttpRequestHeadersMethodImpl\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,39:1\n216#2,2:40\n*S KotlinDebug\n*F\n+ 1 GetHttpRequestHeadersMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/GetHttpRequestHeadersMethodImpl\n*L\n27#1:40,2\n*E\n"})
/* renamed from: ws.u, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1839u extends xs.AbstractC1873a {
    public static final int f = 8;

    @D60.l
    public final java.lang.String[] e = {"getHTTPRequestHeaders"};

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public boolean o() {
        return true;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean = new com.mihoyo.hyperion.web2.bean.JsCallbackBean(0, null, null, 7, null);
        jsCallbackBean.setRetcode(0);
        for (java.util.Map.Entry entry : Re.l0.a.r().entrySet()) {
            jsCallbackBean.getData().put(entry.getKey(), entry.getValue());
        }
        g(fVar, jSParams.getCallback(), jsCallbackBean);
    }
}
