package Xs;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class l implements Ac.n<Ac.g, java.io.InputStream> {

    @D60.l
    public final Q10.e.a a;

    public l(@D60.l Q10.e.a aVar) {
        kotlin.jvm.internal.K.p(aVar, "client");
        this.a = aVar;
    }

    @D60.l
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Ac.n.a<java.io.InputStream> a(@D60.l Ac.g gVar, int i, int i2, @D60.l tc.i iVar) {
        kotlin.jvm.internal.K.p(gVar, "model");
        kotlin.jvm.internal.K.p(iVar, "options");
        return new Ac.n.a<>(gVar, new Xs.g(this.a, gVar));
    }

    @D60.l
    public final Q10.e.a d() {
        return this.a;
    }

    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean b(@D60.l Ac.g gVar) {
        kotlin.jvm.internal.K.p(gVar, "url");
        return true;
    }
}
