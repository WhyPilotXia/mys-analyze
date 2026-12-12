package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class I extends org.apache.commons.compress.archivers.zip.AbstractC1267n {
    public int d;
    public org.apache.commons.compress.archivers.zip.AbstractC1267n.a e;
    public int f;
    public int g;
    public long h;
    public org.apache.commons.compress.archivers.zip.AbstractC1267n.b i;
    public int j;
    public byte[] k;
    public byte[] l;
    public byte[] m;
    public byte[] n;
    public byte[] o;
    public byte[] p;

    public I() {
        super(new org.apache.commons.compress.archivers.zip.h0(23));
    }

    @Override // org.apache.commons.compress.archivers.zip.AbstractC1267n, org.apache.commons.compress.archivers.zip.a0
    public void b(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
        super.b(bArr, i, i2);
        o(bArr, i, i2);
    }

    @Override // org.apache.commons.compress.archivers.zip.AbstractC1267n, org.apache.commons.compress.archivers.zip.a0
    public void g(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
        super.g(bArr, i, i2);
        p(bArr, i, i2);
    }

    public final void k(java.lang.String str, int i, int i2, int i3) throws java.util.zip.ZipException {
        if (i2 + i <= i3) {
            return;
        }
        throw new java.util.zip.ZipException("Invalid X0017_StrongEncryptionHeader: " + str + org.eclipse.jgit.transport.M.c + i + " doesn't fit into " + i3 + " bytes of data at position " + i2);
    }

    public org.apache.commons.compress.archivers.zip.AbstractC1267n.a l() {
        return this.e;
    }

    public org.apache.commons.compress.archivers.zip.AbstractC1267n.b m() {
        return this.i;
    }

    public long n() {
        return this.h;
    }

    public void o(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
        h(12, i2);
        this.d = org.apache.commons.compress.archivers.zip.h0.e(bArr, i);
        this.e = org.apache.commons.compress.archivers.zip.AbstractC1267n.a.getAlgorithmByCode(org.apache.commons.compress.archivers.zip.h0.e(bArr, i + 2));
        this.f = org.apache.commons.compress.archivers.zip.h0.e(bArr, i + 4);
        this.g = org.apache.commons.compress.archivers.zip.h0.e(bArr, i + 6);
        long jF = org.apache.commons.compress.archivers.zip.f0.f(bArr, i + 8);
        this.h = jF;
        if (jF > 0) {
            h(16, i2);
            this.i = org.apache.commons.compress.archivers.zip.AbstractC1267n.b.getAlgorithmByCode(org.apache.commons.compress.archivers.zip.h0.e(bArr, i + 12));
            this.j = org.apache.commons.compress.archivers.zip.h0.e(bArr, i + 14);
        }
    }

    public void p(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
        h(4, i2);
        int iE = org.apache.commons.compress.archivers.zip.h0.e(bArr, i);
        k("ivSize", iE, 4, i2);
        int i3 = i + 4;
        h(i3, iE);
        this.k = java.util.Arrays.copyOfRange(bArr, i3, iE);
        int i4 = iE + 16;
        h(i4, i2);
        int i5 = i + iE;
        this.d = org.apache.commons.compress.archivers.zip.h0.e(bArr, i5 + 6);
        this.e = org.apache.commons.compress.archivers.zip.AbstractC1267n.a.getAlgorithmByCode(org.apache.commons.compress.archivers.zip.h0.e(bArr, i5 + 8));
        this.f = org.apache.commons.compress.archivers.zip.h0.e(bArr, i5 + 10);
        this.g = org.apache.commons.compress.archivers.zip.h0.e(bArr, i5 + 12);
        int iE2 = org.apache.commons.compress.archivers.zip.h0.e(bArr, i5 + 14);
        k("erdSize", iE2, i4, i2);
        int i6 = i5 + 16;
        h(i6, iE2);
        this.l = java.util.Arrays.copyOfRange(bArr, i6, iE2);
        int i7 = iE + 20 + iE2;
        h(i7, i2);
        long jF = org.apache.commons.compress.archivers.zip.f0.f(bArr, i6 + iE2);
        this.h = jF;
        if (jF == 0) {
            h(i7 + 2, i2);
            int iE3 = org.apache.commons.compress.archivers.zip.h0.e(bArr, i5 + 20 + iE2);
            k("vSize", iE3, iE + 22 + iE2, i2);
            if (iE3 < 4) {
                throw new java.util.zip.ZipException("Invalid X0017_StrongEncryptionHeader: vSize " + iE3 + " is too small to hold CRC");
            }
            int i8 = i5 + 22 + iE2;
            int i9 = iE3 - 4;
            h(i8, i9);
            this.o = java.util.Arrays.copyOfRange(bArr, i8, i9);
            int i10 = (i8 + iE3) - 4;
            h(i10, 4);
            this.p = java.util.Arrays.copyOfRange(bArr, i10, 4);
            return;
        }
        h(i7 + 6, i2);
        this.i = org.apache.commons.compress.archivers.zip.AbstractC1267n.b.getAlgorithmByCode(org.apache.commons.compress.archivers.zip.h0.e(bArr, i5 + 20 + iE2));
        int i11 = i5 + 22 + iE2;
        this.j = org.apache.commons.compress.archivers.zip.h0.e(bArr, i11);
        int i12 = i5 + 24 + iE2;
        int iE4 = org.apache.commons.compress.archivers.zip.h0.e(bArr, i12);
        int i13 = this.j;
        if (iE4 < i13) {
            throw new java.util.zip.ZipException("Invalid X0017_StrongEncryptionHeader: resize " + iE4 + " is too small to hold hashSize" + this.j);
        }
        this.m = new byte[i13];
        this.n = new byte[iE4 - i13];
        k("resize", iE4, iE + 24 + iE2, i2);
        java.lang.System.arraycopy(bArr, i12, this.m, 0, this.j);
        int i14 = this.j;
        java.lang.System.arraycopy(bArr, i12 + i14, this.n, 0, iE4 - i14);
        h(iE + 26 + iE2 + iE4 + 2, i2);
        int iE5 = org.apache.commons.compress.archivers.zip.h0.e(bArr, i5 + 26 + iE2 + iE4);
        if (iE5 < 4) {
            throw new java.util.zip.ZipException("Invalid X0017_StrongEncryptionHeader: vSize " + iE5 + " is too small to hold CRC");
        }
        k("vSize", iE5, iE + 22 + iE2 + iE4, i2);
        int i15 = iE5 - 4;
        byte[] bArr2 = new byte[i15];
        this.o = bArr2;
        this.p = new byte[4];
        int i16 = i11 + iE4;
        java.lang.System.arraycopy(bArr, i16, bArr2, 0, i15);
        java.lang.System.arraycopy(bArr, (i16 + iE5) - 4, this.p, 0, 4);
    }
}
