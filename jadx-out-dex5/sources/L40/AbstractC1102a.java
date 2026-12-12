package l40;

@Q30.c
/* renamed from: l40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1102a implements P30.InterfaceC0310j {
    public u40.f c = null;
    public u40.g d = null;
    public u40.InterfaceC1617b e = null;
    public u40.InterfaceC1618c<P30.w> f = null;
    public u40.d<P30.t> g = null;
    public l40.C1110i h = null;
    public final r40.C1528c a = g();
    public final r40.C1527b b = f();

    @Override // P30.InterfaceC0310j
    public void J1(P30.w wVar) throws java.lang.IllegalStateException, P30.C0315o, java.io.IOException {
        if (wVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP response may not be null");
        }
        d();
        wVar.b(this.b.a(this.c, wVar));
    }

    @Override // P30.InterfaceC0310j
    public P30.w N0() throws java.lang.IllegalStateException, P30.C0315o, java.io.IOException {
        d();
        P30.w wVar = (P30.w) this.f.m();
        if (wVar.r().getStatusCode() >= 200) {
            this.h.g();
        }
        return wVar;
    }

    @Override // P30.InterfaceC0311k
    public boolean b0() {
        if (!isOpen() || x()) {
            return true;
        }
        try {
            this.c.b(1);
            return x();
        } catch (java.net.SocketTimeoutException unused) {
            return false;
        } catch (java.io.IOException unused2) {
            return true;
        }
    }

    public abstract void d() throws java.lang.IllegalStateException;

    @Override // P30.InterfaceC0310j
    public void d2(P30.t tVar) throws java.lang.IllegalStateException, P30.C0315o, java.io.IOException {
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        d();
        this.g.a(tVar);
        this.h.f();
    }

    public l40.C1110i e(u40.e eVar, u40.e eVar2) {
        return new l40.C1110i(eVar, eVar2);
    }

    public r40.C1527b f() {
        return new r40.C1527b(new r40.C1529d());
    }

    @Override // P30.InterfaceC0310j
    public void flush() throws java.lang.IllegalStateException, java.io.IOException {
        d();
        s();
    }

    public r40.C1528c g() {
        return new r40.C1528c(new r40.C1530e());
    }

    @Override // P30.InterfaceC0311k
    public P30.InterfaceC0312l getMetrics() {
        return this.h;
    }

    public P30.x j() {
        return new l40.C1107f();
    }

    @Override // P30.InterfaceC0310j
    public void n0(P30.InterfaceC0314n interfaceC0314n) throws java.lang.IllegalStateException, P30.C0315o, java.io.IOException {
        if (interfaceC0314n == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        d();
        if (interfaceC0314n.c() == null) {
            return;
        }
        this.a.b(this.d, interfaceC0314n, interfaceC0314n.c());
    }

    public u40.d<P30.t> o(u40.g gVar, w40.i iVar) {
        return new s40.C1558l(gVar, null, iVar);
    }

    public u40.InterfaceC1618c<P30.w> r(u40.f fVar, P30.x xVar, w40.i iVar) {
        return new s40.C1556j(fVar, null, xVar, iVar);
    }

    public void s() throws java.io.IOException {
        this.d.flush();
    }

    @Override // P30.InterfaceC0310j
    public boolean t1(int i) throws java.lang.IllegalStateException, java.io.IOException {
        d();
        try {
            return this.c.b(i);
        } catch (java.net.SocketTimeoutException unused) {
            return false;
        }
    }

    public void w(u40.f fVar, u40.g gVar, w40.i iVar) {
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
        this.f = r(fVar, j(), iVar);
        this.g = o(gVar, iVar);
        this.h = e(fVar.getMetrics(), gVar.getMetrics());
    }

    public boolean x() {
        u40.InterfaceC1617b interfaceC1617b = this.e;
        return interfaceC1617b != null && interfaceC1617b.d();
    }
}
