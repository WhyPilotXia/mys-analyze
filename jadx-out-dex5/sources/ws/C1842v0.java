package ws;

/* renamed from: ws.v0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1842v0 extends xs.AbstractC1873a {

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.f};

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        if (hVar instanceof com.mihoyo.hyperion.floating.FloatingExpandView) {
            com.mihoyo.hyperion.manager.MihoyoRouter.openNativePage$default(com.mihoyo.hyperion.manager.MihoyoRouter.INSTANCE, Re.p.b(), jSParams.getOptPayload().getPage(), false, false, 12, (java.lang.Object) null);
            return;
        }
        android.app.Activity activityHostActivity = hVar.hostActivity();
        if (activityHostActivity != null) {
            com.mihoyo.hyperion.manager.MihoyoRouter.openNativePage$default(com.mihoyo.hyperion.manager.MihoyoRouter.INSTANCE, activityHostActivity, jSParams.getOptPayload().getPage(), false, false, 12, (java.lang.Object) null);
        }
    }
}
