package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class M implements org.apache.commons.compress.archivers.zip.a0 {
    public static final org.apache.commons.compress.archivers.zip.h0 f = new org.apache.commons.compress.archivers.zip.h0(1);
    public static final java.lang.String g = "Zip64 extended information must contain both size values in the local file header.";
    public org.apache.commons.compress.archivers.zip.X a;
    public org.apache.commons.compress.archivers.zip.X b;
    public org.apache.commons.compress.archivers.zip.X c;
    public org.apache.commons.compress.archivers.zip.f0 d;
    public byte[] e;

    public M() {
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] a() {
        byte[] bArr = new byte[f().c()];
        int iH = h(bArr);
        org.apache.commons.compress.archivers.zip.X x = this.c;
        if (x != null) {
            java.lang.System.arraycopy(x.a(), 0, bArr, iH, 8);
            iH += 8;
        }
        org.apache.commons.compress.archivers.zip.f0 f0Var = this.d;
        if (f0Var != null) {
            java.lang.System.arraycopy(f0Var.a(), 0, bArr, iH, 4);
        }
        return bArr;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void b(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
        byte[] bArr2 = new byte[i2];
        this.e = bArr2;
        java.lang.System.arraycopy(bArr, i, bArr2, 0, i2);
        if (i2 >= 28) {
            g(bArr, i, i2);
            return;
        }
        if (i2 == 24) {
            this.a = new org.apache.commons.compress.archivers.zip.X(bArr, i);
            this.b = new org.apache.commons.compress.archivers.zip.X(bArr, i + 8);
            this.c = new org.apache.commons.compress.archivers.zip.X(bArr, i + 16);
        } else if (i2 % 8 == 4) {
            this.d = new org.apache.commons.compress.archivers.zip.f0(bArr, (i + i2) - 4);
        }
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 c() {
        return new org.apache.commons.compress.archivers.zip.h0(this.a != null ? 16 : 0);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 d() {
        return f;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] e() {
        org.apache.commons.compress.archivers.zip.X x = this.a;
        if (x == null && this.b == null) {
            return Y20.f.a;
        }
        if (x == null || this.b == null) {
            throw new java.lang.IllegalArgumentException(g);
        }
        byte[] bArr = new byte[16];
        h(bArr);
        return bArr;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 f() {
        return new org.apache.commons.compress.archivers.zip.h0((this.a != null ? 8 : 0) + (this.b != null ? 8 : 0) + (this.c == null ? 0 : 8) + (this.d != null ? 4 : 0));
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void g(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
        if (i2 == 0) {
            return;
        }
        if (i2 < 16) {
            throw new java.util.zip.ZipException(g);
        }
        this.a = new org.apache.commons.compress.archivers.zip.X(bArr, i);
        this.b = new org.apache.commons.compress.archivers.zip.X(bArr, i + 8);
        int i3 = i + 16;
        int i4 = i2 - 16;
        if (i4 >= 8) {
            this.c = new org.apache.commons.compress.archivers.zip.X(bArr, i3);
            i3 = i + 24;
            i4 = i2 - 24;
        }
        if (i4 >= 4) {
            this.d = new org.apache.commons.compress.archivers.zip.f0(bArr, i3);
        }
    }

    public final int h(byte[] bArr) {
        int i;
        org.apache.commons.compress.archivers.zip.X x = this.a;
        if (x != null) {
            java.lang.System.arraycopy(x.a(), 0, bArr, 0, 8);
            i = 8;
        } else {
            i = 0;
        }
        org.apache.commons.compress.archivers.zip.X x2 = this.b;
        if (x2 == null) {
            return i;
        }
        java.lang.System.arraycopy(x2.a(), 0, bArr, i, 8);
        return i + 8;
    }

    public org.apache.commons.compress.archivers.zip.X i() {
        return this.b;
    }

    public org.apache.commons.compress.archivers.zip.f0 j() {
        return this.d;
    }

    public org.apache.commons.compress.archivers.zip.X k() {
        return this.c;
    }

    public org.apache.commons.compress.archivers.zip.X l() {
        return this.a;
    }

    public void m(boolean z, boolean z2, boolean z3, boolean z4) throws java.util.zip.ZipException {
        byte[] bArr = this.e;
        if (bArr != null) {
            int i = 0;
            int i2 = (z ? 8 : 0) + (z2 ? 8 : 0) + (z3 ? 8 : 0) + (z4 ? 4 : 0);
            if (bArr.length < i2) {
                throw new java.util.zip.ZipException("Central directory zip64 extended information extra field's length doesn't match central directory data.  Expected length " + i2 + " but is " + this.e.length);
            }
            if (z) {
                this.a = new org.apache.commons.compress.archivers.zip.X(this.e, 0);
                i = 8;
            }
            if (z2) {
                this.b = new org.apache.commons.compress.archivers.zip.X(this.e, i);
                i += 8;
            }
            if (z3) {
                this.c = new org.apache.commons.compress.archivers.zip.X(this.e, i);
                i += 8;
            }
            if (z4) {
                this.d = new org.apache.commons.compress.archivers.zip.f0(this.e, i);
            }
        }
    }

    public void n(org.apache.commons.compress.archivers.zip.X x) {
        this.b = x;
    }

    public void o(org.apache.commons.compress.archivers.zip.f0 f0Var) {
        this.d = f0Var;
    }

    public void p(org.apache.commons.compress.archivers.zip.X x) {
        this.c = x;
    }

    public void q(org.apache.commons.compress.archivers.zip.X x) {
        this.a = x;
    }

    public M(org.apache.commons.compress.archivers.zip.X x, org.apache.commons.compress.archivers.zip.X x2) {
        this(x, x2, null, null);
    }

    public M(org.apache.commons.compress.archivers.zip.X x, org.apache.commons.compress.archivers.zip.X x2, org.apache.commons.compress.archivers.zip.X x3, org.apache.commons.compress.archivers.zip.f0 f0Var) {
        this.a = x;
        this.b = x2;
        this.c = x3;
        this.d = f0Var;
    }
}
