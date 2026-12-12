package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1331g implements org.eclipse.jgit.transport.InterfaceC1361q {
    public java.util.Map<java.lang.String, e60.InterfaceC0783b0> a = java.util.Collections.emptyMap();
    public java.lang.String b;
    public boolean c;
    public java.io.Writer d;

    @Override // org.eclipse.jgit.transport.InterfaceC1361q
    public java.util.Map<java.lang.String, e60.InterfaceC0783b0> O() {
        return this.a;
    }

    public void a(java.util.Map<java.lang.String, e60.InterfaceC0783b0> map) {
        this.a = java.util.Collections.unmodifiableMap(map);
    }

    public java.io.Writer b() {
        if (this.d == null) {
            d(new java.io.StringWriter());
        }
        return this.d;
    }

    @Override // org.eclipse.jgit.transport.InterfaceC1361q
    public final java.util.Collection<e60.InterfaceC0783b0> b1() {
        return this.a.values();
    }

    public void c() throws H50.T {
        if (this.c) {
            throw new H50.T(P50.a.d().t8);
        }
        this.c = true;
    }

    @Override // org.eclipse.jgit.transport.InterfaceC1361q, java.lang.AutoCloseable
    public abstract void close();

    public void d(java.io.Writer writer) {
        if (this.d != null) {
            throw new java.lang.IllegalStateException(P50.a.d().Ld);
        }
        this.d = writer;
    }

    public void e(java.lang.String str) {
        this.b = str;
    }

    @Override // org.eclipse.jgit.transport.InterfaceC1361q
    public final e60.InterfaceC0783b0 g0(java.lang.String str) {
        return this.a.get(str);
    }

    @Override // org.eclipse.jgit.transport.InterfaceC1361q
    public java.lang.String l() {
        java.io.Writer writer = this.d;
        return writer != null ? writer.toString() : "";
    }

    @Override // org.eclipse.jgit.transport.InterfaceC1361q
    public java.lang.String u0() {
        return this.b;
    }
}
