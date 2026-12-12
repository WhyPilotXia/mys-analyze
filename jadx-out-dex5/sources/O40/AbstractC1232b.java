package o40;

@java.lang.Deprecated
/* renamed from: o40.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1232b {
    public final a40.InterfaceC0497e a;
    public final a40.s b;
    public volatile c40.C0547b c;
    public volatile java.lang.Object d;
    public volatile c40.C0551f e;

    public AbstractC1232b(a40.InterfaceC0497e interfaceC0497e, c40.C0547b c0547b) {
        if (interfaceC0497e == null) {
            throw new java.lang.IllegalArgumentException("Connection operator may not be null");
        }
        this.a = interfaceC0497e;
        this.b = interfaceC0497e.a();
        this.c = c0547b;
        this.e = null;
    }

    public java.lang.Object a() {
        return this.d;
    }

    public void b(y40.InterfaceC1890f interfaceC1890f, w40.i iVar) throws java.io.IOException {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("Parameters must not be null.");
        }
        if (this.e == null || !this.e.k()) {
            throw new java.lang.IllegalStateException("Connection not open.");
        }
        if (!this.e.a()) {
            throw new java.lang.IllegalStateException("Protocol layering without a tunnel not supported.");
        }
        if (this.e.g()) {
            throw new java.lang.IllegalStateException("Multiple protocol layering not supported.");
        }
        this.a.c(this.b, this.e.t(), interfaceC1890f, iVar);
        this.e.l(this.b.h());
    }

    public void c(c40.C0547b c0547b, y40.InterfaceC1890f interfaceC1890f, w40.i iVar) throws java.io.IOException {
        if (c0547b == null) {
            throw new java.lang.IllegalArgumentException("Route must not be null.");
        }
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("Parameters must not be null.");
        }
        if (this.e != null && this.e.k()) {
            throw new java.lang.IllegalStateException("Connection already open.");
        }
        this.e = new c40.C0551f(c0547b);
        P30.q qVarB = c0547b.b();
        this.a.b(this.b, qVarB != null ? qVarB : c0547b.t(), c0547b.getLocalAddress(), interfaceC1890f, iVar);
        c40.C0551f c0551f = this.e;
        if (c0551f == null) {
            throw new java.io.InterruptedIOException("Request aborted");
        }
        if (qVarB == null) {
            c0551f.j(this.b.h());
        } else {
            c0551f.i(qVarB, this.b.h());
        }
    }

    public void d(java.lang.Object obj) {
        this.d = obj;
    }

    public void e() {
        this.e = null;
        this.d = null;
    }

    public void f(P30.q qVar, boolean z, w40.i iVar) throws java.io.IOException {
        if (qVar == null) {
            throw new java.lang.IllegalArgumentException("Next proxy must not be null.");
        }
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("Parameters must not be null.");
        }
        if (this.e == null || !this.e.k()) {
            throw new java.lang.IllegalStateException("Connection not open.");
        }
        this.b.G1(null, qVar, z, iVar);
        this.e.o(qVar, z);
    }

    public void g(boolean z, w40.i iVar) throws java.io.IOException {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("Parameters must not be null.");
        }
        if (this.e == null || !this.e.k()) {
            throw new java.lang.IllegalStateException("Connection not open.");
        }
        if (this.e.a()) {
            throw new java.lang.IllegalStateException("Connection is already tunnelled.");
        }
        this.b.G1(null, this.e.t(), z, iVar);
        this.e.p(z);
    }
}
