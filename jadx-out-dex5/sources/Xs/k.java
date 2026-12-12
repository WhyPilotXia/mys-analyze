package Xs;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class k extends Bc.a<Xs.h> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(@D60.l Xs.l lVar) {
        super(lVar);
        kotlin.jvm.internal.K.p(lVar, "concreteLoader");
    }

    @D60.m
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public Ac.n.a<java.io.InputStream> a(@D60.l Xs.h hVar, int i, int i2, @D60.l tc.i iVar) throws java.io.UnsupportedEncodingException {
        kotlin.jvm.internal.K.p(hVar, "model");
        kotlin.jvm.internal.K.p(iVar, "options");
        hVar.t();
        Ac.n.a aVarA = super.a(hVar, i, i2, iVar);
        java.lang.String strG = hVar.g();
        if (aVarA == null) {
            return null;
        }
        Ac.g gVar = new Ac.g(strG);
        java.util.List list = aVarA.b;
        com.bumptech.glide.load.data.d dVar = aVarA.c;
        kotlin.jvm.internal.K.o(dVar, "fetcher");
        return new Ac.n.a<>(gVar, list, new Xs.e(dVar, hVar));
    }

    @D60.l
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public java.lang.String f(@D60.l Xs.h hVar, int i, int i2, @D60.l tc.i iVar) {
        kotlin.jvm.internal.K.p(hVar, "model");
        kotlin.jvm.internal.K.p(iVar, "options");
        java.lang.String strQ = hVar.q();
        return strQ == null ? "" : strQ;
    }

    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean b(@D60.l Xs.h hVar) {
        kotlin.jvm.internal.K.p(hVar, "model");
        return true;
    }
}
