package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class y0 extends e60.AbstractC0793i {
    public final java.io.Writer e;
    public boolean f;

    public y0() {
        this(new java.io.PrintWriter(new java.io.OutputStreamWriter(java.lang.System.err, java.nio.charset.StandardCharsets.UTF_8)));
    }

    @Override // e60.AbstractC0793i
    public void d(java.lang.String str, int i) throws java.io.IOException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        i(sb, str, i);
        sb.append(b60.C0535b.h);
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
        k(sb);
    }

    @Override // e60.AbstractC0793i
    public void g(java.lang.String str, int i, int i2, int i3) throws java.io.IOException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        j(sb, str, i, i2, i3);
        k(sb);
    }

    public final void i(java.lang.StringBuilder sb, java.lang.String str, int i) {
        sb.append("\r");
        sb.append(str);
        sb.append(": ");
        while (sb.length() < 25) {
            sb.append(' ');
        }
        sb.append(i);
    }

    public final void j(java.lang.StringBuilder sb, java.lang.String str, int i, int i2, int i3) {
        sb.append("\r");
        sb.append(str);
        sb.append(": ");
        while (sb.length() < 25) {
            sb.append(' ');
        }
        java.lang.String strValueOf = java.lang.String.valueOf(i2);
        java.lang.String strValueOf2 = java.lang.String.valueOf(i);
        while (strValueOf2.length() < strValueOf.length()) {
            strValueOf2 = org.eclipse.jgit.transport.M.c + strValueOf2;
        }
        if (i3 < 100) {
            sb.append(' ');
        }
        if (i3 < 10) {
            sb.append(' ');
        }
        sb.append(i3);
        sb.append("% (");
        sb.append(strValueOf2);
        sb.append(K50.c.r);
        sb.append(strValueOf);
        sb.append(")");
    }

    public final void k(java.lang.StringBuilder sb) throws java.io.IOException {
        if (this.f) {
            try {
                this.e.write(sb.toString());
                this.e.flush();
            } catch (java.io.IOException unused) {
                this.f = false;
            }
        }
    }

    public y0(java.io.Writer writer) {
        this.e = writer;
        this.f = true;
    }
}
