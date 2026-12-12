package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class E implements org.apache.commons.compress.archivers.zip.a0 {
    public static final org.apache.commons.compress.archivers.zip.h0 d = new org.apache.commons.compress.archivers.zip.h0(10);
    public static final org.apache.commons.compress.archivers.zip.h0 e = new org.apache.commons.compress.archivers.zip.h0(1);
    public static final org.apache.commons.compress.archivers.zip.h0 f = new org.apache.commons.compress.archivers.zip.h0(24);
    public static final long g = -116444736000000000L;
    public org.apache.commons.compress.archivers.zip.X a;
    public org.apache.commons.compress.archivers.zip.X b;
    public org.apache.commons.compress.archivers.zip.X c;

    public E() {
        org.apache.commons.compress.archivers.zip.X x = org.apache.commons.compress.archivers.zip.X.z;
        this.a = x;
        this.b = x;
        this.c = x;
    }

    public static org.apache.commons.compress.archivers.zip.X h(java.util.Date date) {
        if (date == null) {
            return null;
        }
        return new org.apache.commons.compress.archivers.zip.X((date.getTime() * 10000) - g);
    }

    public static java.util.Date w(org.apache.commons.compress.archivers.zip.X x) {
        if (x == null || org.apache.commons.compress.archivers.zip.X.z.equals(x)) {
            return null;
        }
        return new java.util.Date((x.d() + g) / 10000);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] a() {
        return e();
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void b(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
        p();
        g(bArr, i, i2);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 c() {
        return new org.apache.commons.compress.archivers.zip.h0(32);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 d() {
        return d;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] e() {
        byte[] bArr = new byte[c().c()];
        java.lang.System.arraycopy(e.a(), 0, bArr, 4, 2);
        java.lang.System.arraycopy(f.a(), 0, bArr, 6, 2);
        java.lang.System.arraycopy(this.a.a(), 0, bArr, 8, 8);
        java.lang.System.arraycopy(this.b.a(), 0, bArr, 16, 8);
        java.lang.System.arraycopy(this.c.a(), 0, bArr, 24, 8);
        return bArr;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof org.apache.commons.compress.archivers.zip.E)) {
            return false;
        }
        org.apache.commons.compress.archivers.zip.E e2 = (org.apache.commons.compress.archivers.zip.E) obj;
        org.apache.commons.compress.archivers.zip.X x = this.a;
        org.apache.commons.compress.archivers.zip.X x2 = e2.a;
        if (x != x2 && (x == null || !x.equals(x2))) {
            return false;
        }
        org.apache.commons.compress.archivers.zip.X x3 = this.b;
        org.apache.commons.compress.archivers.zip.X x4 = e2.b;
        if (x3 != x4 && (x3 == null || !x3.equals(x4))) {
            return false;
        }
        org.apache.commons.compress.archivers.zip.X x5 = this.c;
        org.apache.commons.compress.archivers.zip.X x6 = e2.c;
        return x5 == x6 || (x5 != null && x5.equals(x6));
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 f() {
        return c();
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void g(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
        int i3 = i2 + i;
        int iC = i + 4;
        while (iC + 4 <= i3) {
            org.apache.commons.compress.archivers.zip.h0 h0Var = new org.apache.commons.compress.archivers.zip.h0(bArr, iC);
            int i4 = iC + 2;
            if (h0Var.equals(e)) {
                o(bArr, i4, i3 - i4);
                return;
            }
            iC = i4 + new org.apache.commons.compress.archivers.zip.h0(bArr, i4).c() + 2;
        }
    }

    public int hashCode() {
        org.apache.commons.compress.archivers.zip.X x = this.a;
        int iRotateLeft = org.chromium.net.M.C4;
        if (x != null) {
            iRotateLeft = (-123) ^ x.hashCode();
        }
        org.apache.commons.compress.archivers.zip.X x2 = this.b;
        if (x2 != null) {
            iRotateLeft ^= java.lang.Integer.rotateLeft(x2.hashCode(), 11);
        }
        org.apache.commons.compress.archivers.zip.X x3 = this.c;
        return x3 != null ? iRotateLeft ^ java.lang.Integer.rotateLeft(x3.hashCode(), 22) : iRotateLeft;
    }

    public java.util.Date i() {
        return w(this.b);
    }

    public org.apache.commons.compress.archivers.zip.X j() {
        return this.b;
    }

    public java.util.Date k() {
        return w(this.c);
    }

    public org.apache.commons.compress.archivers.zip.X l() {
        return this.c;
    }

    public java.util.Date m() {
        return w(this.a);
    }

    public org.apache.commons.compress.archivers.zip.X n() {
        return this.a;
    }

    public final void o(byte[] bArr, int i, int i2) {
        if (i2 >= 26) {
            if (f.equals(new org.apache.commons.compress.archivers.zip.h0(bArr, i))) {
                this.a = new org.apache.commons.compress.archivers.zip.X(bArr, i + 2);
                this.b = new org.apache.commons.compress.archivers.zip.X(bArr, i + 10);
                this.c = new org.apache.commons.compress.archivers.zip.X(bArr, i + 18);
            }
        }
    }

    public final void p() {
        org.apache.commons.compress.archivers.zip.X x = org.apache.commons.compress.archivers.zip.X.z;
        this.a = x;
        this.b = x;
        this.c = x;
    }

    public void q(java.util.Date date) {
        r(h(date));
    }

    public void r(org.apache.commons.compress.archivers.zip.X x) {
        if (x == null) {
            x = org.apache.commons.compress.archivers.zip.X.z;
        }
        this.b = x;
    }

    public void s(java.util.Date date) {
        t(h(date));
    }

    public void t(org.apache.commons.compress.archivers.zip.X x) {
        if (x == null) {
            x = org.apache.commons.compress.archivers.zip.X.z;
        }
        this.c = x;
    }

    public java.lang.String toString() {
        return "0x000A Zip Extra Field: Modify:[" + m() + "]  Access:[" + i() + "]  Create:[" + k() + "] ";
    }

    public void u(java.util.Date date) {
        v(h(date));
    }

    public void v(org.apache.commons.compress.archivers.zip.X x) {
        if (x == null) {
            x = org.apache.commons.compress.archivers.zip.X.z;
        }
        this.a = x;
    }
}
