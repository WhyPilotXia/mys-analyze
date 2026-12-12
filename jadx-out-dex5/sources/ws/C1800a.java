package ws;

@x0.v(parameters = 0)
/* renamed from: ws.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1800a extends xs.AbstractC1873a {
    public static final int f = 8;

    @D60.l
    public final java.lang.String[] e = {"showToast"};

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        if (kotlin.jvm.internal.K.g(jSParams.getMethod(), "showToast")) {
            Re.P.I0(Re.p.b(), jSParams.getOptPayload().getToast(), false, false, 6, (java.lang.Object) null);
        }
    }
}
