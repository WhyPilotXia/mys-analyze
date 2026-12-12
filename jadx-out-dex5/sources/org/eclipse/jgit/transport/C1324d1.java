package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.d1, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1324d1 extends e60.AbstractC0793i {
    public final java.io.OutputStream e;
    public boolean f = true;

    public C1324d1(java.io.OutputStream outputStream) {
        this.e = outputStream;
    }

    private void i(java.lang.StringBuilder sb, java.lang.String str, int i) {
        sb.append(str);
        sb.append(": ");
        sb.append(i);
    }

    private void j(java.lang.StringBuilder sb, java.lang.String str, int i, int i2, int i3) {
        sb.append(str);
        sb.append(": ");
        if (i3 < 100) {
            sb.append(' ');
        }
        if (i3 < 10) {
            sb.append(' ');
        }
        sb.append(i3);
        sb.append("% (");
        sb.append(i);
        sb.append(K50.c.r);
        sb.append(i2);
        sb.append(")");
    }

    private void k(java.lang.StringBuilder sb) throws java.io.IOException {
        if (this.f) {
            try {
                this.e.write(e60.C0805v.b(sb.toString()));
                this.e.flush();
            } catch (java.io.IOException unused) {
                this.f = false;
            }
        }
    }

    @Override // e60.AbstractC0793i
    public void d(java.lang.String str, int i) throws java.io.IOException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        i(sb, str, i);
        sb.append(", done\n");
        k(sb);
    }

    @Override // e60.AbstractC0793i
    public void e(java.lang.String str, int i, int i2, int i3) throws java.io.IOException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        j(sb, str, i, i2, i3);
        sb.append(b60.C0535b.h);
        k(sb);
    }

    @Override // e60.AbstractC0793i
    public void f(java.lang.String str, int i) throws java.io.IOException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        i(sb, str, i);
        sb.append("   \r");
        k(sb);
    }

    @Override // e60.AbstractC0793i
    public void g(java.lang.String str, int i, int i2, int i3) throws java.io.IOException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        j(sb, str, i, i2, i3);
        sb.append("   \r");
        k(sb);
    }
}
