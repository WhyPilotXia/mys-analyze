package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class L implements org.apache.commons.compress.archivers.zip.a0, java.lang.Cloneable, java.io.Serializable {
    public static final org.apache.commons.compress.archivers.zip.h0 d = new org.apache.commons.compress.archivers.zip.h0(30837);
    public static final org.apache.commons.compress.archivers.zip.h0 e = new org.apache.commons.compress.archivers.zip.h0(0);
    public static final java.math.BigInteger f = java.math.BigInteger.valueOf(1000);
    public static final long g = 1;
    public int a = 1;
    public java.math.BigInteger b;
    public java.math.BigInteger c;

    public L() {
        j();
    }

    private void j() {
        java.math.BigInteger bigInteger = f;
        this.b = bigInteger;
        this.c = bigInteger;
    }

    public static byte[] m(byte[] bArr) {
        if (bArr == null) {
            return bArr;
        }
        int length = bArr.length;
        int i = 0;
        for (int i2 = 0; i2 < length && bArr[i2] == 0; i2++) {
            i++;
        }
        int iMax = java.lang.Math.max(1, bArr.length - i);
        byte[] bArr2 = new byte[iMax];
        int length2 = iMax - (bArr.length - i);
        java.lang.System.arraycopy(bArr, i, bArr2, length2, iMax - length2);
        return bArr2;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] a() {
        return Y20.f.a;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void b(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 c() {
        byte[] bArrM = m(this.b.toByteArray());
        int length = bArrM == null ? 0 : bArrM.length;
        byte[] bArrM2 = m(this.c.toByteArray());
        return new org.apache.commons.compress.archivers.zip.h0(length + 3 + (bArrM2 != null ? bArrM2.length : 0));
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 d() {
        return d;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] e() {
        byte[] byteArray = this.b.toByteArray();
        byte[] byteArray2 = this.c.toByteArray();
        byte[] bArrM = m(byteArray);
        int length = bArrM != null ? bArrM.length : 0;
        byte[] bArrM2 = m(byteArray2);
        int length2 = bArrM2 != null ? bArrM2.length : 0;
        byte[] bArr = new byte[length + 3 + length2];
        if (bArrM != null) {
            org.apache.commons.compress.archivers.zip.k0.k(bArrM);
        }
        if (bArrM2 != null) {
            org.apache.commons.compress.archivers.zip.k0.k(bArrM2);
        }
        bArr[0] = org.apache.commons.compress.archivers.zip.k0.t(this.a);
        bArr[1] = org.apache.commons.compress.archivers.zip.k0.t(length);
        if (bArrM != null) {
            java.lang.System.arraycopy(bArrM, 0, bArr, 2, length);
        }
        int i = 2 + length;
        int i2 = length + 3;
        bArr[i] = org.apache.commons.compress.archivers.zip.k0.t(length2);
        if (bArrM2 != null) {
            java.lang.System.arraycopy(bArrM2, 0, bArr, i2, length2);
        }
        return bArr;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof org.apache.commons.compress.archivers.zip.L)) {
            return false;
        }
        org.apache.commons.compress.archivers.zip.L l = (org.apache.commons.compress.archivers.zip.L) obj;
        return this.a == l.a && this.b.equals(l.b) && this.c.equals(l.c);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 f() {
        return e;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void g(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
        j();
        if (i2 < 3) {
            throw new java.util.zip.ZipException("X7875_NewUnix length is too short, only " + i2 + " bytes");
        }
        int i3 = i + 1;
        this.a = org.apache.commons.compress.archivers.zip.k0.m(bArr[i]);
        int i4 = i + 2;
        int iM = org.apache.commons.compress.archivers.zip.k0.m(bArr[i3]);
        int i5 = iM + 3;
        if (i5 > i2) {
            throw new java.util.zip.ZipException("X7875_NewUnix invalid: uidSize " + iM + " doesn't fit into " + i2 + " bytes");
        }
        int i6 = iM + i4;
        this.b = new java.math.BigInteger(1, org.apache.commons.compress.archivers.zip.k0.k(java.util.Arrays.copyOfRange(bArr, i4, i6)));
        int i7 = i6 + 1;
        int iM2 = org.apache.commons.compress.archivers.zip.k0.m(bArr[i6]);
        if (i5 + iM2 <= i2) {
            this.c = new java.math.BigInteger(1, org.apache.commons.compress.archivers.zip.k0.k(java.util.Arrays.copyOfRange(bArr, i7, iM2 + i7)));
            return;
        }
        throw new java.util.zip.ZipException("X7875_NewUnix invalid: gidSize " + iM2 + " doesn't fit into " + i2 + " bytes");
    }

    public long h() {
        return org.apache.commons.compress.archivers.zip.k0.b(this.c);
    }

    public int hashCode() {
        return (java.lang.Integer.rotateLeft(this.b.hashCode(), 16) ^ (this.a * (-1234567))) ^ this.c.hashCode();
    }

    public long i() {
        return org.apache.commons.compress.archivers.zip.k0.b(this.b);
    }

    public void k(long j) {
        this.c = org.apache.commons.compress.archivers.zip.k0.j(j);
    }

    public void l(long j) {
        this.b = org.apache.commons.compress.archivers.zip.k0.j(j);
    }

    public java.lang.String toString() {
        return "0x7875 Zip Extra Field: UID=" + this.b + " GID=" + this.c;
    }
}
