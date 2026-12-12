package org.apache.commons.compress.archivers.zip;

/* renamed from: org.apache.commons.compress.archivers.zip.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1260g extends java.io.InputStream implements Y20.s {
    public final java.io.InputStream a;
    public org.apache.commons.compress.archivers.zip.C1257d b;
    public final int c;
    public final int d;
    public final int e;
    public org.apache.commons.compress.archivers.zip.C1256c f;
    public org.apache.commons.compress.archivers.zip.C1256c g;
    public org.apache.commons.compress.archivers.zip.C1256c h;
    public final org.apache.commons.compress.archivers.zip.C1259f i = new org.apache.commons.compress.archivers.zip.C1259f(32768);
    public long j;
    public long k;

    public C1260g(int i, int i2, java.io.InputStream inputStream) {
        if (i != 4096 && i != 8192) {
            throw new java.lang.IllegalArgumentException("The dictionary size must be 4096 or 8192");
        }
        if (i2 != 2 && i2 != 3) {
            throw new java.lang.IllegalArgumentException("The number of trees must be 2 or 3");
        }
        this.c = i;
        this.d = i2;
        this.e = i2;
        this.a = inputStream;
    }

    @Override // Y20.s
    public long a() {
        return this.b.f() + this.k;
    }

    @Override // Y20.s
    public long b() {
        return this.j;
    }

    public final void c() throws java.io.IOException {
        d();
        int iR = this.b.r();
        if (iR == -1) {
            return;
        }
        if (iR == 1) {
            org.apache.commons.compress.archivers.zip.C1256c c1256c = this.f;
            int iC = c1256c != null ? c1256c.c(this.b) : this.b.w();
            if (iC == -1) {
                return;
            }
            this.i.d(iC);
            return;
        }
        int i = this.c == 4096 ? 6 : 7;
        int iS = (int) this.b.s(i);
        int iC2 = this.h.c(this.b);
        if (iC2 != -1 || iS > 0) {
            int i2 = (iC2 << i) | iS;
            int iC3 = this.g.c(this.b);
            if (iC3 == 63) {
                long jS = this.b.s(8);
                if (jS == -1) {
                    return;
                } else {
                    iC3 = (int) (iC3 + jS);
                }
            }
            this.i.b(i2 + 1, iC3 + this.e);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.a.close();
    }

    public final void d() throws java.io.IOException {
        if (this.b == null) {
            Y20.m mVar = new Y20.m(new Y20.l(this.a));
            try {
                if (this.d == 3) {
                    this.f = org.apache.commons.compress.archivers.zip.C1256c.b(mVar, 256);
                }
                this.g = org.apache.commons.compress.archivers.zip.C1256c.b(mVar, 64);
                this.h = org.apache.commons.compress.archivers.zip.C1256c.b(mVar, 64);
                this.k += mVar.d();
                mVar.close();
                this.b = new org.apache.commons.compress.archivers.zip.C1257d(this.a);
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    try {
                        mVar.close();
                    } catch (java.lang.Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        if (!this.i.a()) {
            try {
                c();
            } catch (java.lang.IllegalArgumentException e) {
                throw new java.io.IOException("bad IMPLODE stream", e);
            }
        }
        int iC = this.i.c();
        if (iC > -1) {
            this.j++;
        }
        return iC;
    }
}
