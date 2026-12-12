package o40;

@java.lang.Deprecated
/* renamed from: o40.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1233c extends o40.AbstractC1231a {
    public volatile o40.AbstractC1232b f;

    public AbstractC1233c(a40.InterfaceC0495c interfaceC0495c, o40.AbstractC1232b abstractC1232b) {
        super(interfaceC0495c, abstractC1232b.b);
        this.f = abstractC1232b;
    }

    @Override // a40.q
    public void B0(P30.q qVar, boolean z, w40.i iVar) throws java.io.IOException {
        o40.AbstractC1232b abstractC1232bZ = z();
        x(abstractC1232bZ);
        abstractC1232bZ.f(qVar, z, iVar);
    }

    @Override // a40.q
    public void E0(y40.InterfaceC1890f interfaceC1890f, w40.i iVar) throws java.io.IOException {
        o40.AbstractC1232b abstractC1232bZ = z();
        x(abstractC1232bZ);
        abstractC1232bZ.b(interfaceC1890f, iVar);
    }

    @Override // a40.q
    public void G(c40.C0547b c0547b, y40.InterfaceC1890f interfaceC1890f, w40.i iVar) throws java.io.IOException {
        o40.AbstractC1232b abstractC1232bZ = z();
        x(abstractC1232bZ);
        abstractC1232bZ.c(c0547b, interfaceC1890f, iVar);
    }

    @Override // a40.q
    public void V1(java.lang.Object obj) {
        o40.AbstractC1232b abstractC1232bZ = z();
        x(abstractC1232bZ);
        abstractC1232bZ.d(obj);
    }

    @Override // P30.InterfaceC0311k, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        o40.AbstractC1232b abstractC1232bZ = z();
        if (abstractC1232bZ != null) {
            abstractC1232bZ.e();
        }
        a40.s sVarR = r();
        if (sVarR != null) {
            sVarR.close();
        }
    }

    @Override // o40.AbstractC1231a
    public synchronized void g() {
        this.f = null;
        super.g();
    }

    @Override // a40.q
    public java.lang.Object getState() {
        o40.AbstractC1232b abstractC1232bZ = z();
        x(abstractC1232bZ);
        return abstractC1232bZ.a();
    }

    @Override // a40.q
    public void i1(boolean z, w40.i iVar) throws java.io.IOException {
        o40.AbstractC1232b abstractC1232bZ = z();
        x(abstractC1232bZ);
        abstractC1232bZ.g(z, iVar);
    }

    @Override // a40.q, a40.p
    public c40.C0547b n() {
        o40.AbstractC1232b abstractC1232bZ = z();
        x(abstractC1232bZ);
        if (abstractC1232bZ.e == null) {
            return null;
        }
        return abstractC1232bZ.e.n();
    }

    @Override // P30.InterfaceC0311k
    public void shutdown() throws java.io.IOException {
        o40.AbstractC1232b abstractC1232bZ = z();
        if (abstractC1232bZ != null) {
            abstractC1232bZ.e();
        }
        a40.s sVarR = r();
        if (sVarR != null) {
            sVarR.shutdown();
        }
    }

    public final void w() {
        if (this.f == null) {
            throw new o40.C1235e();
        }
    }

    public void x(o40.AbstractC1232b abstractC1232b) {
        if (s() || abstractC1232b == null) {
            throw new o40.C1235e();
        }
    }

    public o40.AbstractC1232b z() {
        return this.f;
    }
}
