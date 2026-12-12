package ws;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class r1 extends xs.AbstractC1873a {

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.r0};

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ky.N0 v(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.setRetcode(-100);
        return Ky.N0.a;
    }

    public static final Ky.N0 w(com.mihoyo.hyperion.model.bean.game.center.bean.GameRoleBean gameRoleBean, com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.setRetcode(0);
        jsCallbackBean.getData().putAll(com.mihoyo.hyperion.utils.BridgeUtils.INSTANCE.convertRoleToMap(gameRoleBean));
        return Ky.N0.a;
    }

    public static final Ky.N0 x(java.lang.Exception exc, com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.setMessage(java.lang.String.valueOf(exc.getMessage()));
        jsCallbackBean.setRetcode(-1);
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
    public boolean q() {
        return false;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        androidx.appcompat.app.AppCompatActivity appCompatActivityHostActivity = hVar.hostActivity();
        if ((appCompatActivityHostActivity instanceof androidx.appcompat.app.AppCompatActivity ? appCompatActivityHostActivity : null) == null) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("UGCMethodImpl", "activity is null return");
            return;
        }
        if (!kotlin.jvm.internal.K.g(jSParams.getMethod(), rs.C1539a.r0)) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("UGCMethodImpl", "invoke method not found");
            return;
        }
        try {
            if (!Qq.e.a.k0()) {
                xs.AbstractC1873a.i(this, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.o1
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return ws.r1.v((com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                    }
                }, 4, null);
                return;
            }
            final com.mihoyo.hyperion.model.bean.game.center.bean.GameRoleBean gameRoleBeanQ = Jh.f.a.q();
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("UGCMethodImpl", "getCurrentRole: " + gameRoleBeanQ);
            xs.AbstractC1873a.i(this, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.p1
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.r1.w(gameRoleBeanQ, (com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            }, 4, null);
        } catch (java.lang.Exception e) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.e("UGCMethodImpl", "showRegionRoleDialog error: " + e);
            xs.AbstractC1873a.i(this, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.q1
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.r1.x(e, (com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            }, 4, null);
        }
    }
}
