package org.apache.commons.compress.archivers.zip;

/* renamed from: org.apache.commons.compress.archivers.zip.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1263j implements java.lang.Cloneable {
    public static final int g = 1;
    public static final int h = 2;
    public static final int i = 4;
    public static final int j = 8;
    public static final int k = 64;
    public static final int l = 2048;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public int e;
    public int f;

    public static org.apache.commons.compress.archivers.zip.C1263j e(byte[] bArr, int i2) {
        int iE = org.apache.commons.compress.archivers.zip.h0.e(bArr, i2);
        org.apache.commons.compress.archivers.zip.C1263j c1263j = new org.apache.commons.compress.archivers.zip.C1263j();
        c1263j.f((iE & 8) != 0);
        c1263j.i((iE & 2048) != 0);
        c1263j.h((iE & 64) != 0);
        c1263j.g((iE & 1) != 0);
        c1263j.e = (iE & 2) != 0 ? 8192 : 4096;
        c1263j.f = (iE & 4) != 0 ? 3 : 2;
        return c1263j;
    }

    public void a(byte[] bArr, int i2) {
        org.apache.commons.compress.archivers.zip.h0.f((this.b ? 8 : 0) | (this.a ? 2048 : 0) | (this.c ? 1 : 0) | (this.d ? 64 : 0), bArr, i2);
    }

    public byte[] b() {
        byte[] bArr = new byte[2];
        a(bArr, 0);
        return bArr;
    }

    public int c() {
        return this.f;
    }

    public java.lang.Object clone() {
        try {
            return super.clone();
        } catch (java.lang.CloneNotSupportedException e) {
            throw new java.lang.RuntimeException("GeneralPurposeBit is not Cloneable?", e);
        }
    }

    public int d() {
        return this.e;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof org.apache.commons.compress.archivers.zip.C1263j)) {
            return false;
        }
        org.apache.commons.compress.archivers.zip.C1263j c1263j = (org.apache.commons.compress.archivers.zip.C1263j) obj;
        return c1263j.c == this.c && c1263j.d == this.d && c1263j.a == this.a && c1263j.b == this.b;
    }

    public void f(boolean z) {
        this.b = z;
    }

    public void g(boolean z) {
        this.c = z;
    }

    public void h(boolean z) {
        this.d = z;
        if (z) {
            g(true);
        }
    }

    public int hashCode() {
        return (((((((this.c ? 1 : 0) * 17) + (this.d ? 1 : 0)) * 13) + (this.a ? 1 : 0)) * 7) + (this.b ? 1 : 0)) * 3;
    }

    public void i(boolean z) {
        this.a = z;
    }

    public boolean j() {
        return this.b;
    }

    public boolean k() {
        return this.c;
    }

    public boolean l() {
        return this.c && this.d;
    }

    public boolean m() {
        return this.a;
    }
}
