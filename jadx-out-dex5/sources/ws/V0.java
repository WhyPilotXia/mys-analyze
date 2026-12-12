package ws;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class V0 extends xs.AbstractC1873a {

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.i};

    public static final void t(As.d dVar, com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        android.widget.ImageView imageViewL3 = dVar.l3();
        if (imageViewL3 != null) {
            km.a.j(imageViewL3, jSParams.getOptPayload().getEnable() && Qq.e.a.P());
        }
    }

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l final com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        android.app.Activity activityHostActivity = hVar.hostActivity();
        final As.d dVar = activityHostActivity instanceof As.d ? (As.d) activityHostActivity : null;
        if (dVar == null) {
            return;
        }
        activityHostActivity.runOnUiThread(new java.lang.Runnable() { // from class: ws.U0
            @Override // java.lang.Runnable
            public final void run() {
                ws.V0.t(dVar, jSParams);
            }
        });
    }
}
