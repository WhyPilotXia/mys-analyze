package l40;

@Q30.c
/* renamed from: l40.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1103b implements P30.z {
    public u40.f c = null;
    public u40.g d = null;
    public u40.InterfaceC1617b e = null;
    public u40.InterfaceC1618c<P30.t> f = null;
    public u40.d<P30.w> g = null;
    public l40.C1110i h = null;
    public final r40.C1528c a = d();
    public final r40.C1527b b = c();

    @Override // P30.z
    public void D1(P30.w wVar) throws java.lang.IllegalStateException, P30.C0315o, java.io.IOException {
        if (wVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP response may not be null");
        }
        a();
        this.g.a(wVar);
        if (wVar.r().getStatusCode() >= 200) {
            this.h.g();
        }
    }

    @Override // P30.z
    public void W(P30.InterfaceC0314n interfaceC0314n) throws java.lang.IllegalStateException, P30.C0315o, java.io.IOException {
        if (interfaceC0314n == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        a();
        interfaceC0314n.b(this.b.a(this.c, interfaceC0314n));
    }

    public abstract void a() throws java.lang.IllegalStateException;

    public l40.C1110i b(u40.e eVar, u40.e eVar2) {
        return new l40.C1110i(eVar, eVar2);
    }

    @Override // P30.InterfaceC0311k
    public boolean b0() {
        if (!isOpen() || r()) {
            return true;
        }
        try {
            this.c.b(1);
            return r();
        } catch (java.io.IOException unused) {
            return true;
        }
    }

    public r40.C1527b c() {
        return new r40.C1527b(new r40.C1526a(new r40.C1529d(0)));
    }

    public r40.C1528c d() {
        return new r40.C1528c(new r40.C1530e());
    }

    public P30.u e() {
        return new l40.C1106e();
    }

    public u40.InterfaceC1618c<P30.t> f(u40.f fVar, P30.u uVar, w40.i iVar) {
        return new s40.C1555i(fVar, null, uVar, iVar);
    }

    @Override // P30.z
    public void flush() throws java.lang.IllegalStateException, java.io.IOException {
        a();
        j();
    }

    public u40.d<P30.w> g(u40.g gVar, w40.i iVar) {
        return new s40.C1560n(gVar, null, iVar);
    }

    @Override // P30.InterfaceC0311k
    public P30.InterfaceC0312l getMetrics() {
        return this.h;
    }

    public void j() throws java.io.IOException {
        this.d.flush();
    }

    @Override // P30.z
    public void j0(P30.w wVar) throws P30.C0315o, java.io.IOException {
        if (wVar.c() == null) {
            return;
        }
        this.a.b(this.d, wVar, wVar.c());
    }

    public void o(u40.f fVar, u40.g gVar, w40.i iVar) {
        if (fVar == null) {
            throw new java.lang.IllegalArgumentException("Input session buffer may not be null");
        }
        if (gVar == null) {
            throw new java.lang.IllegalArgumentException("Output session buffer may not be null");
        }
        this.c = fVar;
        this.d = gVar;
        if (fVar instanceof u40.InterfaceC1617b) {
            this.e = (u40.InterfaceC1617b) fVar;
        }
        this.f = f(fVar, e(), iVar);
        this.g = g(gVar, iVar);
        this.h = b(fVar.getMetrics(), gVar.getMetrics());
    }

    public boolean r() {
        u40.InterfaceC1617b interfaceC1617b = this.e;
        return interfaceC1617b != null && interfaceC1617b.d();
    }

    @Override // P30.z
    public P30.t r2() throws java.lang.IllegalStateException, P30.C0315o, java.io.IOException {
        a();
        P30.t tVar = (P30.t) this.f.m();
        this.h.f();
        return tVar;
    }
}
