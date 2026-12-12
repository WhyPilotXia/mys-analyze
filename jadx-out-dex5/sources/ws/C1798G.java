package ws;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nMessageMethodImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/MessageMethodImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n1869#2,2:56\n*S KotlinDebug\n*F\n+ 1 MessageMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/MessageMethodImpl\n*L\n42#1:56,2\n*E\n"})
/* renamed from: ws.G, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1798G extends xs.AbstractC1873a {
    public static final int f = 8;

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.u, rs.C1539a.v, rs.C1539a.t};

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        android.app.Activity activityHostActivity = hVar.hostActivity();
        java.lang.String method = jSParams.getMethod();
        int iHashCode = method.hashCode();
        if (iHashCode == -2003762904) {
            if (method.equals(rs.C1539a.u)) {
                As.e.a.e(java.lang.String.valueOf(activityHostActivity), jSParams.getOptPayload().getName());
                return;
            }
            return;
        }
        if (iHashCode == -390163729) {
            if (method.equals(rs.C1539a.v)) {
                As.e.a.f(java.lang.String.valueOf(activityHostActivity), jSParams.getOptPayload().getName());
                return;
            }
            return;
        }
        if (iHashCode == 1490029383 && method.equals(rs.C1539a.t)) {
            As.e eVar = As.e.a;
            if (eVar.d(java.lang.String.valueOf(activityHostActivity), jSParams.getOptPayload().getName())) {
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("JS_BRIDGE_POSTMESSAGE page:" + activityHostActivity + "  msg:" + jSParams.getOptPayload().getMessage());
                java.util.Iterator<T> it = eVar.b(java.lang.String.valueOf(activityHostActivity)).iterator();
                while (it.hasNext()) {
                    h(fVar, (java.lang.String) it.next(), jSParams.getOptPayload().getMessage());
                }
            }
        }
    }
}
