package s40;

@Q30.c
/* renamed from: s40.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1555i extends s40.AbstractC1547a<P30.t> {
    public final P30.u j;
    public final z40.C1928b k;

    public C1555i(u40.f fVar, v40.InterfaceC1674w interfaceC1674w, P30.u uVar, w40.i iVar) {
        super(fVar, interfaceC1674w, iVar);
        if (uVar == null) {
            throw new java.lang.IllegalArgumentException("Request factory may not be null");
        }
        this.j = uVar;
        this.k = new z40.C1928b(128);
    }

    @Override // s40.AbstractC1547a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public P30.t a(u40.f fVar) throws P30.C0315o, P30.G, java.io.IOException {
        this.k.l();
        if (fVar.a(this.k) == -1) {
            throw new P30.C0301a("Client closed connection");
        }
        return this.j.b(this.e.e(this.k, new v40.C1675x(0, this.k.s())));
    }
}
