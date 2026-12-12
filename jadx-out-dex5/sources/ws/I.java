package ws;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class I extends xs.AbstractC1873a {
    public static final int f = 8;

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.C, rs.C1539a.D};

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ky.N0 t(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.getData().put("authorized", java.lang.Boolean.valueOf(Re.p.e(Re.p.b())));
        return Ky.N0.a;
    }

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        java.lang.String method = jSParams.getMethod();
        if (kotlin.jvm.internal.K.g(method, rs.C1539a.C)) {
            xs.AbstractC1873a.i(this, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.H
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.I.t((com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            }, 4, null);
            return;
        }
        if (kotlin.jvm.internal.K.g(method, rs.C1539a.D)) {
            android.app.Activity activityHostActivity = hVar.hostActivity();
            if (activityHostActivity == null) {
                activityHostActivity = null;
            }
            if (activityHostActivity == null) {
                return;
            }
            Re.p.h(activityHostActivity);
        }
    }
}
