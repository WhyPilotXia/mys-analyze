package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class h0 implements java.lang.Cloneable, java.io.Serializable {
    public static final org.apache.commons.compress.archivers.zip.h0 b = new org.apache.commons.compress.archivers.zip.h0(0);
    public static final long c = 1;
    public final int a;

    public h0(int i) {
        this.a = i;
    }

    public static byte[] b(int i) {
        byte[] bArr = new byte[2];
        f(i, bArr, 0);
        return bArr;
    }

    public static int d(byte[] bArr) {
        return e(bArr, 0);
    }

    public static int e(byte[] bArr, int i) {
        return (int) Y20.f.f(bArr, i, 2);
    }

    public static void f(int i, byte[] bArr, int i2) {
        Y20.f.j(bArr, i, i2, 2);
    }

    public byte[] a() {
        byte[] bArr = new byte[2];
        Y20.f.j(bArr, this.a, 0, 2);
        return bArr;
    }

    public int c() {
        return this.a;
    }

    public java.lang.Object clone() {
        try {
            return super.clone();
        } catch (java.lang.CloneNotSupportedException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    public boolean equals(java.lang.Object obj) {
        return (obj instanceof org.apache.commons.compress.archivers.zip.h0) && this.a == ((org.apache.commons.compress.archivers.zip.h0) obj).c();
    }

    public int hashCode() {
        return this.a;
    }

    public java.lang.String toString() {
        return "ZipShort value: " + this.a;
    }

    public h0(byte[] bArr) {
        this(bArr, 0);
    }

    public h0(byte[] bArr, int i) {
        this.a = e(bArr, i);
    }
}
