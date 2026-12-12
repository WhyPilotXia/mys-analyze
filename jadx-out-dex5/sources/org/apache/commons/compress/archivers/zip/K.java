package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class K implements org.apache.commons.compress.archivers.zip.a0, java.lang.Cloneable, java.io.Serializable {
    public static final org.apache.commons.compress.archivers.zip.h0 h = new org.apache.commons.compress.archivers.zip.h0(21589);
    public static final long i = 1;
    public static final byte j = 1;
    public static final byte k = 2;
    public static final byte l = 4;
    public byte a;
    public boolean b;
    public boolean c;
    public boolean d;
    public org.apache.commons.compress.archivers.zip.f0 e;
    public org.apache.commons.compress.archivers.zip.f0 f;
    public org.apache.commons.compress.archivers.zip.f0 g;

    public static org.apache.commons.compress.archivers.zip.f0 A(long j2) {
        if (j2 >= -2147483648L && j2 <= 2147483647L) {
            return new org.apache.commons.compress.archivers.zip.f0(j2);
        }
        throw new java.lang.IllegalArgumentException("X5455 timestamps must fit in a signed 32 bit integer: " + j2);
    }

    public static java.util.Date B(org.apache.commons.compress.archivers.zip.f0 f0Var) {
        if (f0Var != null) {
            return new java.util.Date(f0Var.c() * 1000);
        }
        return null;
    }

    public static org.apache.commons.compress.archivers.zip.f0 h(java.util.Date date) {
        if (date == null) {
            return null;
        }
        return A(date.getTime() / 1000);
    }

    private void s() {
        x((byte) 0);
        this.e = null;
        this.f = null;
        this.g = null;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] a() {
        return java.util.Arrays.copyOf(e(), f().c());
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void b(byte[] bArr, int i2, int i3) throws java.util.zip.ZipException {
        s();
        g(bArr, i2, i3);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 c() {
        int i2 = 0;
        int i3 = (this.b ? 4 : 0) + 1 + ((!this.c || this.f == null) ? 0 : 4);
        if (this.d && this.g != null) {
            i2 = 4;
        }
        return new org.apache.commons.compress.archivers.zip.h0(i3 + i2);
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 d() {
        return h;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] e() {
        org.apache.commons.compress.archivers.zip.f0 f0Var;
        org.apache.commons.compress.archivers.zip.f0 f0Var2;
        byte[] bArr = new byte[c().c()];
        bArr[0] = 0;
        int i2 = 1;
        if (this.b) {
            bArr[0] = (byte) 1;
            java.lang.System.arraycopy(this.e.a(), 0, bArr, 1, 4);
            i2 = 5;
        }
        if (this.c && (f0Var2 = this.f) != null) {
            bArr[0] = (byte) (bArr[0] | 2);
            java.lang.System.arraycopy(f0Var2.a(), 0, bArr, i2, 4);
            i2 += 4;
        }
        if (this.d && (f0Var = this.g) != null) {
            bArr[0] = (byte) (bArr[0] | 4);
            java.lang.System.arraycopy(f0Var.a(), 0, bArr, i2, 4);
        }
        return bArr;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof org.apache.commons.compress.archivers.zip.K)) {
            return false;
        }
        org.apache.commons.compress.archivers.zip.K k2 = (org.apache.commons.compress.archivers.zip.K) obj;
        if ((this.a & 7) != (k2.a & 7)) {
            return false;
        }
        org.apache.commons.compress.archivers.zip.f0 f0Var = this.e;
        org.apache.commons.compress.archivers.zip.f0 f0Var2 = k2.e;
        if (f0Var != f0Var2 && (f0Var == null || !f0Var.equals(f0Var2))) {
            return false;
        }
        org.apache.commons.compress.archivers.zip.f0 f0Var3 = this.f;
        org.apache.commons.compress.archivers.zip.f0 f0Var4 = k2.f;
        if (f0Var3 != f0Var4 && (f0Var3 == null || !f0Var3.equals(f0Var4))) {
            return false;
        }
        org.apache.commons.compress.archivers.zip.f0 f0Var5 = this.g;
        org.apache.commons.compress.archivers.zip.f0 f0Var6 = k2.g;
        return f0Var5 == f0Var6 || (f0Var5 != null && f0Var5.equals(f0Var6));
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 f() {
        return new org.apache.commons.compress.archivers.zip.h0((this.b ? 4 : 0) + 1);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void g(byte[] bArr, int i2, int i3) throws java.util.zip.ZipException {
        int i4;
        int i5;
        s();
        if (i3 < 1) {
            throw new java.util.zip.ZipException("X5455_ExtendedTimestamp too short, only " + i3 + " bytes");
        }
        int i6 = i3 + i2;
        int i7 = i2 + 1;
        x(bArr[i2]);
        if (!this.b || (i5 = i2 + 5) > i6) {
            this.b = false;
        } else {
            this.e = new org.apache.commons.compress.archivers.zip.f0(bArr, i7);
            i7 = i5;
        }
        if (!this.c || (i4 = i7 + 4) > i6) {
            this.c = false;
        } else {
            this.f = new org.apache.commons.compress.archivers.zip.f0(bArr, i7);
            i7 = i4;
        }
        if (!this.d || i7 + 4 > i6) {
            this.d = false;
        } else {
            this.g = new org.apache.commons.compress.archivers.zip.f0(bArr, i7);
        }
    }

    public int hashCode() {
        int iRotateLeft = (this.a & 7) * org.chromium.net.M.C4;
        org.apache.commons.compress.archivers.zip.f0 f0Var = this.e;
        if (f0Var != null) {
            iRotateLeft ^= f0Var.hashCode();
        }
        org.apache.commons.compress.archivers.zip.f0 f0Var2 = this.f;
        if (f0Var2 != null) {
            iRotateLeft ^= java.lang.Integer.rotateLeft(f0Var2.hashCode(), 11);
        }
        org.apache.commons.compress.archivers.zip.f0 f0Var3 = this.g;
        return f0Var3 != null ? iRotateLeft ^ java.lang.Integer.rotateLeft(f0Var3.hashCode(), 22) : iRotateLeft;
    }

    public java.util.Date i() {
        return B(this.f);
    }

    public org.apache.commons.compress.archivers.zip.f0 j() {
        return this.f;
    }

    public java.util.Date k() {
        return B(this.g);
    }

    public org.apache.commons.compress.archivers.zip.f0 l() {
        return this.g;
    }

    public byte m() {
        return this.a;
    }

    public java.util.Date n() {
        return B(this.e);
    }

    public org.apache.commons.compress.archivers.zip.f0 o() {
        return this.e;
    }

    public boolean p() {
        return this.b;
    }

    public boolean q() {
        return this.c;
    }

    public boolean r() {
        return this.d;
    }

    public void t(java.util.Date date) {
        u(h(date));
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("0x5455 Zip Extra Field: Flags=");
        sb.append(java.lang.Integer.toBinaryString(org.apache.commons.compress.archivers.zip.k0.t(this.a)));
        sb.append(org.eclipse.jgit.transport.M.c);
        if (this.b && this.e != null) {
            java.util.Date dateN = n();
            sb.append(" Modify:[");
            sb.append(dateN);
            sb.append("] ");
        }
        if (this.c && this.f != null) {
            java.util.Date dateI = i();
            sb.append(" Access:[");
            sb.append(dateI);
            sb.append("] ");
        }
        if (this.d && this.g != null) {
            java.util.Date dateK = k();
            sb.append(" Create:[");
            sb.append(dateK);
            sb.append("] ");
        }
        return sb.toString();
    }

    public void u(org.apache.commons.compress.archivers.zip.f0 f0Var) {
        this.c = f0Var != null;
        byte b = this.a;
        this.a = (byte) (f0Var != null ? b | 2 : b & (-3));
        this.f = f0Var;
    }

    public void v(java.util.Date date) {
        w(h(date));
    }

    public void w(org.apache.commons.compress.archivers.zip.f0 f0Var) {
        this.d = f0Var != null;
        byte b = this.a;
        this.a = (byte) (f0Var != null ? b | 4 : b & (-5));
        this.g = f0Var;
    }

    public void x(byte b) {
        this.a = b;
        this.b = (b & 1) == 1;
        this.c = (b & 2) == 2;
        this.d = (b & 4) == 4;
    }

    public void y(java.util.Date date) {
        z(h(date));
    }

    public void z(org.apache.commons.compress.archivers.zip.f0 f0Var) {
        this.b = f0Var != null;
        this.a = (byte) (f0Var != null ? 1 | this.a : this.a & (-2));
        this.e = f0Var;
    }
}
