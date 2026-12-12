package ws;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nPageUIMethodImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageUIMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/PageUIMethodImpl\n+ 2 BaseJsMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/base/BaseJsMethodImpl\n*L\n1#1,57:1\n95#2,11:58\n*S KotlinDebug\n*F\n+ 1 PageUIMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/PageUIMethodImpl\n*L\n27#1:58,11\n*E\n"})
/* renamed from: ws.k0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1821k0 extends xs.AbstractC1873a {
    public static final int f = 8;

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.g, rs.C1539a.F, rs.C1539a.g0};

    public static final Ky.N0 v(ws.C1821k0 c1821k0, yu.f fVar, com.mihoyo.hyperion.web2.bean.JSParams jSParams, final int i) {
        xs.AbstractC1873a.i(c1821k0, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.j0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.C1821k0.w(i, (com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
            }
        }, 4, null);
        return Ky.N0.a;
    }

    public static final Ky.N0 w(int i, com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.setRetcode(0);
        jsCallbackBean.getData().put("statusBarHeight", java.lang.String.valueOf(i / Re.S0.a.b()));
        return Ky.N0.a;
    }

    public static final Ky.N0 x(boolean z, com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.setRetcode(0);
        jsCallbackBean.getData().put(rs.C1539a.g0, java.lang.Boolean.valueOf(!z));
        return Ky.N0.a;
    }

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l final yu.f fVar, @D60.l yu.h hVar, @D60.l final com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        android.app.Activity activityHostActivity;
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        java.lang.String method = jSParams.getMethod();
        int iHashCode = method.hashCode();
        if (iHashCode == -482608985) {
            if (!method.equals(rs.C1539a.g) || (activityHostActivity = hVar.hostActivity()) == null) {
                return;
            }
            activityHostActivity.finish();
            return;
        }
        final boolean z = false;
        if (iHashCode != -449556206) {
            if (iHashCode == 204192608 && method.equals(rs.C1539a.g0)) {
                com.mihoyo.sora.web.core.CommWebActivity commWebActivityHostActivity = hVar.hostActivity();
                boolean z2 = commWebActivityHostActivity instanceof com.mihoyo.sora.web.core.CommWebActivity;
                boolean zG = z2 ? kotlin.jvm.internal.K.g(commWebActivityHostActivity.hostWebView().getHost(), fVar.getHost()) : false;
                if (z2 && zG) {
                    z = true;
                }
                xs.AbstractC1873a.i(this, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.i0
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return ws.C1821k0.x(z, (com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                    }
                }, 4, null);
                return;
            }
            return;
        }
        if (method.equals(rs.C1539a.F)) {
            yu.f fVarHostActivity = hVar.hostActivity();
            if (!(fVarHostActivity instanceof As.g)) {
                fVarHostActivity = hVar.hostWebView();
                if (!(fVarHostActivity instanceof As.g)) {
                    fVarHostActivity = null;
                }
            }
            As.g gVarC = (As.g) fVarHostActivity;
            if (gVarC == null) {
                gVarC = As.g.v1.c();
            }
            gVarC.A1(false, new kotlin.jvm.functions.Function1() { // from class: ws.h0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.C1821k0.v(this.a, fVar, jSParams, ((java.lang.Integer) obj).intValue());
                }
            });
        }
    }
}
