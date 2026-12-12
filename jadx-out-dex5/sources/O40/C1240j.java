package o40;

@Q30.d
/* renamed from: o40.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1240j extends s40.AbstractC1547a<P30.s> {
    public final N30.a j;
    public final P30.x k;
    public final z40.C1928b l;
    public final int m;

    public C1240j(u40.f fVar, v40.InterfaceC1674w interfaceC1674w, P30.x xVar, w40.i iVar) {
        super(fVar, interfaceC1674w, iVar);
        this.j = N30.i.q(getClass());
        if (xVar == null) {
            throw new java.lang.IllegalArgumentException("Response factory may not be null");
        }
        this.k = xVar;
        this.l = new z40.C1928b(128);
        this.m = d(iVar);
    }

    @Override // s40.AbstractC1547a
    public P30.s a(u40.f fVar) throws P30.C0315o, P30.G, java.io.IOException {
        int i = 0;
        while (true) {
            this.l.l();
            int iA = fVar.a(this.l);
            if (iA == -1 && i == 0) {
                throw new P30.F("The target server failed to respond");
            }
            v40.C1675x c1675x = new v40.C1675x(0, this.l.s());
            if (this.e.a(this.l, c1675x)) {
                return this.k.b(this.e.d(this.l, c1675x), null);
            }
            if (iA == -1 || i >= this.m) {
                break;
            }
            if (this.j.f()) {
                this.j.o("Garbage in response: " + this.l.toString());
            }
            i++;
        }
        throw new P30.H("The server failed to respond with a valid HTTP response");
    }

    public int d(w40.i iVar) {
        return iVar.k(b40.InterfaceC0523a.o, Integer.MAX_VALUE);
    }
}
