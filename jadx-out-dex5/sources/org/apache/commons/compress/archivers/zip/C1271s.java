package org.apache.commons.compress.archivers.zip;

/* renamed from: org.apache.commons.compress.archivers.zip.s, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1271s implements org.apache.commons.compress.archivers.zip.a0 {
    public static final org.apache.commons.compress.archivers.zip.h0 d = new org.apache.commons.compress.archivers.zip.h0(41246);
    public static final int e = 2;
    public static final int f = 32768;
    public short a;
    public boolean b;
    public int c;

    public C1271s() {
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] a() {
        return org.apache.commons.compress.archivers.zip.h0.b(this.a | (this.b ? Short.MIN_VALUE : (short) 0));
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void b(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
        if (i2 >= 2) {
            int iE = org.apache.commons.compress.archivers.zip.h0.e(bArr, i);
            this.a = (short) (iE & 32767);
            this.b = (iE & 32768) != 0;
        } else {
            throw new java.util.zip.ZipException("Too short content for ResourceAlignmentExtraField (0xa11e): " + i2);
        }
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 c() {
        return new org.apache.commons.compress.archivers.zip.h0(this.c + 2);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 d() {
        return d;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] e() {
        byte[] bArr = new byte[this.c + 2];
        org.apache.commons.compress.archivers.zip.h0.f(this.a | (this.b ? Short.MIN_VALUE : (short) 0), bArr, 0);
        return bArr;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 f() {
        return new org.apache.commons.compress.archivers.zip.h0(2);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void g(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
        b(bArr, i, i2);
        this.c = i2 - 2;
    }

    public boolean h() {
        return this.b;
    }

    public short i() {
        return this.a;
    }

    public C1271s(int i) {
        this(i, false);
    }

    public C1271s(int i, boolean z) {
        this(i, z, 0);
    }

    public C1271s(int i, boolean z, int i2) {
        if (i < 0 || i > 32767) {
            throw new java.lang.IllegalArgumentException("Alignment must be between 0 and 0x7fff, was: " + i);
        }
        if (i2 >= 0) {
            this.a = (short) i;
            this.b = z;
            this.c = i2;
        } else {
            throw new java.lang.IllegalArgumentException("Padding must not be negative, was: " + i2);
        }
    }
}
