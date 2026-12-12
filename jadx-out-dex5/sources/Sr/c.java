package Sr;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class c {

    @D60.l
    public static final Sr.c a = new Sr.c();
    public static final int b = 0;

    public final void a(@D60.l android.content.Context context, @D60.l Sr.d dVar, @D60.l Sr.b bVar) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(dVar, ht.c.e);
        kotlin.jvm.internal.K.p(bVar, "playerInitFactory");
        try {
            bVar.create().a(context, dVar);
        } catch (java.lang.Exception e) {
            Zr.h.a.a("initVideoConfig error: " + e);
        }
    }
}
