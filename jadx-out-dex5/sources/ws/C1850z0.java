package ws;

/* renamed from: ws.z0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1850z0 extends xs.AbstractC1873a {

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.w};

    /* renamed from: ws.z0$a */
    public interface a extends Of.o.a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ky.N0 v(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.setRetcode(0);
        jsCallbackBean.getData().put("isRealname", "true");
        return Ky.N0.a;
    }

    public static final void w(ws.C1850z0 c1850z0, yu.f fVar, com.mihoyo.hyperion.web2.bean.JSParams jSParams, final boolean z) {
        xs.AbstractC1873a.i(c1850z0, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.w0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.C1850z0.x(z, (com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
            }
        }, 4, null);
    }

    public static final Ky.N0 x(boolean z, com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.setRetcode(0);
        jsCallbackBean.getData().put("isRealname", java.lang.String.valueOf(z));
        return Ky.N0.a;
    }

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l final yu.f fVar, @D60.l yu.h hVar, @D60.l final com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        if (Qq.e.a.N()) {
            xs.AbstractC1873a.i(this, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.x0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.C1850z0.v((com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            }, 4, null);
            return;
        }
        android.app.Activity activityHostActivity = hVar.hostActivity();
        if (activityHostActivity != null) {
            z(activityHostActivity, new ws.C1850z0.a() { // from class: ws.y0
                public final void a(boolean z) {
                    ws.C1850z0.w(this.a, fVar, jSParams, z);
                }
            });
        }
    }

    public final void z(android.content.Context context, ws.C1850z0.a aVar) {
        com.mihoyo.hyperion.biz.login.certification.ui.CertificationActivity.g.c(context, aVar);
    }
}
