package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.s0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1367s0 {
    public static final long g = 500;
    public static final char[] h = {Y30.f.h, '\\', '|', '/'};
    public final java.io.OutputStream a;
    public java.lang.String b;
    public int c;
    public boolean d = true;
    public boolean e;
    public long f;

    public C1367s0(java.io.OutputStream outputStream) {
        this.a = outputStream;
    }

    public void a(java.lang.String str, long j, java.util.concurrent.TimeUnit timeUnit) throws java.io.IOException {
        this.b = str;
        this.c = 0;
        this.e = false;
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        if (j > 0) {
            this.f = jCurrentTimeMillis + timeUnit.toMillis(j);
        } else {
            c(jCurrentTimeMillis);
        }
    }

    public void b(java.lang.String str) throws java.io.IOException {
        if (this.e) {
            e(java.lang.String.valueOf('\r') + this.b + "... " + str + b60.C0535b.h);
        }
    }

    public final void c(long j) throws java.io.IOException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(this.b.length() + 16);
        sb.append('\r');
        sb.append(this.b);
        sb.append("... (");
        sb.append(h[this.c]);
        sb.append(")  ");
        this.e = true;
        e(sb.toString());
        this.f = j + 500;
    }

    public void d() throws java.io.IOException {
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        if (jCurrentTimeMillis >= this.f) {
            c(jCurrentTimeMillis);
            this.c = (this.c + 1) % h.length;
        }
    }

    public final void e(java.lang.String str) throws java.io.IOException {
        if (this.d) {
            try {
                this.a.write(str.getBytes(java.nio.charset.StandardCharsets.UTF_8));
                this.a.flush();
            } catch (java.io.IOException unused) {
                this.d = false;
            }
        }
    }
}
