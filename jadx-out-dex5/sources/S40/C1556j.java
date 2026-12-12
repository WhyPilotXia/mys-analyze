package s40;

@Q30.c
/* renamed from: s40.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1556j extends s40.AbstractC1547a<P30.w> {
    public final P30.x j;
    public final z40.C1928b k;

    public C1556j(u40.f fVar, v40.InterfaceC1674w interfaceC1674w, P30.x xVar, w40.i iVar) {
        super(fVar, interfaceC1674w, iVar);
        if (xVar == null) {
            throw new java.lang.IllegalArgumentException("Response factory may not be null");
        }
        this.j = xVar;
        this.k = new z40.C1928b(128);
    }

    @Override // s40.AbstractC1547a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public P30.w a(u40.f fVar) throws P30.C0315o, P30.G, java.io.IOException {
        this.k.l();
        if (fVar.a(this.k) == -1) {
            throw new P30.F("The target server failed to respond");
        }
        return this.j.b(this.e.d(this.k, new v40.C1675x(0, this.k.s())), null);
    }
}
