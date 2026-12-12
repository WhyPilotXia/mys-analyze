package org.apache.commons.compress.archivers.zip;

/* renamed from: org.apache.commons.compress.archivers.zip.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1255b implements org.apache.commons.compress.archivers.zip.a0, org.apache.commons.compress.archivers.zip.InterfaceC1277y, java.lang.Cloneable {
    public static final org.apache.commons.compress.archivers.zip.h0 g = new org.apache.commons.compress.archivers.zip.h0(30062);
    public static final int h = 14;
    public int a;
    public int b;
    public int c;
    public boolean e;
    public java.lang.String d = "";
    public java.util.zip.CRC32 f = new java.util.zip.CRC32();

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] a() {
        return e();
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void b(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
        g(bArr, i, i2);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 c() {
        return new org.apache.commons.compress.archivers.zip.h0(i().getBytes().length + 14);
    }

    public java.lang.Object clone() {
        try {
            org.apache.commons.compress.archivers.zip.C1255b c1255b = (org.apache.commons.compress.archivers.zip.C1255b) super.clone();
            c1255b.f = new java.util.zip.CRC32();
            return c1255b;
        } catch (java.lang.CloneNotSupportedException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 d() {
        return g;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] e() {
        int iC = c().c();
        int i = iC - 4;
        byte[] bArr = new byte[i];
        java.lang.System.arraycopy(org.apache.commons.compress.archivers.zip.h0.b(j()), 0, bArr, 0, 2);
        byte[] bytes = i().getBytes();
        java.lang.System.arraycopy(org.apache.commons.compress.archivers.zip.f0.b(bytes.length), 0, bArr, 2, 4);
        java.lang.System.arraycopy(org.apache.commons.compress.archivers.zip.h0.b(l()), 0, bArr, 6, 2);
        java.lang.System.arraycopy(org.apache.commons.compress.archivers.zip.h0.b(h()), 0, bArr, 8, 2);
        java.lang.System.arraycopy(bytes, 0, bArr, 10, bytes.length);
        this.f.reset();
        this.f.update(bArr);
        byte[] bArr2 = new byte[iC];
        java.lang.System.arraycopy(org.apache.commons.compress.archivers.zip.f0.b(this.f.getValue()), 0, bArr2, 0, 4);
        java.lang.System.arraycopy(bArr, 0, bArr2, 4, i);
        return bArr2;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 f() {
        return c();
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void g(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
        if (i2 < 14) {
            throw new java.util.zip.ZipException("The length is too short, only " + i2 + " bytes, expected at least 14");
        }
        long jF = org.apache.commons.compress.archivers.zip.f0.f(bArr, i);
        int i3 = i2 - 4;
        byte[] bArr2 = new byte[i3];
        java.lang.System.arraycopy(bArr, i + 4, bArr2, 0, i3);
        this.f.reset();
        this.f.update(bArr2);
        long value = this.f.getValue();
        if (jF != value) {
            throw new java.util.zip.ZipException("Bad CRC checksum, expected " + java.lang.Long.toHexString(jF) + " instead of " + java.lang.Long.toHexString(value));
        }
        int iE = org.apache.commons.compress.archivers.zip.h0.e(bArr2, 0);
        int iF = (int) org.apache.commons.compress.archivers.zip.f0.f(bArr2, 2);
        if (iF < 0 || iF > i2 - 14) {
            throw new java.util.zip.ZipException("Bad symbolic link name length " + iF + " in ASI extra field");
        }
        this.b = org.apache.commons.compress.archivers.zip.h0.e(bArr2, 6);
        this.c = org.apache.commons.compress.archivers.zip.h0.e(bArr2, 8);
        if (iF == 0) {
            this.d = "";
        } else {
            byte[] bArr3 = new byte[iF];
            java.lang.System.arraycopy(bArr2, 10, bArr3, 0, iF);
            this.d = new java.lang.String(bArr3);
        }
        o((iE & 16384) != 0);
        r(iE);
    }

    public int h() {
        return this.c;
    }

    public java.lang.String i() {
        return this.d;
    }

    public int j() {
        return this.a;
    }

    public int k(int i) {
        return (i & 4095) | (n() ? 40960 : m() ? 16384 : 32768);
    }

    public int l() {
        return this.b;
    }

    public boolean m() {
        return this.e && !n();
    }

    public boolean n() {
        return !i().isEmpty();
    }

    public void o(boolean z) {
        this.e = z;
        this.a = k(this.a);
    }

    public void p(int i) {
        this.c = i;
    }

    public void q(java.lang.String str) {
        this.d = str;
        this.a = k(this.a);
    }

    public void r(int i) {
        this.a = k(i);
    }

    public void s(int i) {
        this.b = i;
    }
}
