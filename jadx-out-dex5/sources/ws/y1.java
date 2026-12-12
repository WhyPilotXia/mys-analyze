package ws;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class y1 extends xs.AbstractC1873a {

    @D60.l
    public static final ws.y1.a f = new ws.y1.a(null);
    public static final int g = 8;

    @D60.l
    public static final java.lang.String h = "onWebViewShown";

    @D60.l
    public static final java.lang.String i = "onWebViewHidden";

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.n0};

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@D60.l yu.f fVar) {
            kotlin.jvm.internal.K.p(fVar, "iWebView");
            As.q.p(As.q.a, fVar, ws.y1.i, null, 2, null);
        }

        public final void b(@D60.l yu.f fVar) {
            kotlin.jvm.internal.K.p(fVar, "iWebView");
            As.q.p(As.q.a, fVar, ws.y1.h, null, 2, null);
        }

        public a() {
        }
    }

    public interface b {
        boolean e();
    }

    public static final Ky.N0 t(boolean z, com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.getData().put("isShown", java.lang.Boolean.valueOf(z));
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
        super.r(fVar, hVar, jSParams);
        android.content.ComponentCallbacks2 componentCallbacks2HostActivity = hVar.hostActivity();
        final boolean zE = fVar instanceof ws.y1.b ? ((ws.y1.b) fVar).e() : hVar instanceof ws.y1.b ? ((ws.y1.b) hVar).e() : componentCallbacks2HostActivity instanceof ws.y1.b ? ((ws.y1.b) componentCallbacks2HostActivity).e() : fVar instanceof android.view.View ? ((android.view.View) fVar).isShown() : false;
        xs.AbstractC1873a.i(this, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.x1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.y1.t(zE, (com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
            }
        }, 4, null);
    }
}
