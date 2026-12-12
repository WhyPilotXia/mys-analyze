package ws;

@kotlin.jvm.internal.r0({"SMAP\nGetDSMethodImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetDSMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/GetDSMethodImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,63:1\n1878#2,3:64\n*S KotlinDebug\n*F\n+ 1 GetDSMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/GetDSMethodImpl\n*L\n54#1:64,3\n*E\n"})
/* renamed from: ws.t, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1837t extends xs.AbstractC1873a {

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.L, rs.C1539a.M};

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ky.N0 v(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.setRetcode(0);
        java.util.Map data = jsCallbackBean.getData();
        bn.a aVar = bn.a.a;
        int[] iArr = Ff.a.n;
        kotlin.jvm.internal.K.o(iArr, "LK2");
        data.put("DS", com.mihoyo.hyperion.net.bbbbb.a2222(aVar.b(iArr)));
        return Ky.N0.a;
    }

    public static final Ky.N0 w(com.mihoyo.hyperion.web2.bean.JSParams jSParams, ws.C1837t c1837t, com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.setRetcode(0);
        java.util.HashMap<java.lang.String, java.lang.String> query = jSParams.getOptPayload().getQuery();
        jsCallbackBean.getData().put("DS", com.mihoyo.hyperion.net.aaaaa.b5555(jSParams.getOptPayload().getBody(), query.size() > 0 ? c1837t.u(query) : ""));
        return Ky.N0.a;
    }

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public boolean o() {
        return true;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l final com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        java.lang.String method = jSParams.getMethod();
        if (kotlin.jvm.internal.K.g(method, rs.C1539a.L)) {
            xs.AbstractC1873a.i(this, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.r
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.C1837t.v((com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            }, 4, null);
        } else if (kotlin.jvm.internal.K.g(method, rs.C1539a.M)) {
            xs.AbstractC1873a.i(this, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.s
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.C1837t.w(jSParams, this, (com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            }, 4, null);
        }
    }

    public final java.lang.String u(java.util.Map<java.lang.String, java.lang.String> map) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int i = 0;
        for (java.lang.Object obj : Ny.S.t5(map.keySet())) {
            int i2 = i + 1;
            if (i < 0) {
                Ny.H.Z();
            }
            java.lang.String str = (java.lang.String) obj;
            if (i != 0) {
                sb.append(Y30.i.b);
            }
            sb.append(str);
            sb.append("=");
            sb.append(map.get(str));
            i = i2;
        }
        java.lang.String string = sb.toString();
        kotlin.jvm.internal.K.o(string, "toString(...)");
        return string;
    }
}
