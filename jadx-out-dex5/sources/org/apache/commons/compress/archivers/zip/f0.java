package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f0 implements java.lang.Cloneable, java.io.Serializable {
    public static final long b = 1;
    public static final org.apache.commons.compress.archivers.zip.f0 c = new org.apache.commons.compress.archivers.zip.f0(33639248L);
    public static final org.apache.commons.compress.archivers.zip.f0 d = new org.apache.commons.compress.archivers.zip.f0(67324752L);
    public static final org.apache.commons.compress.archivers.zip.f0 e = new org.apache.commons.compress.archivers.zip.f0(134695760L);
    public static final org.apache.commons.compress.archivers.zip.f0 f = new org.apache.commons.compress.archivers.zip.f0(4294967295L);
    public static final org.apache.commons.compress.archivers.zip.f0 g = new org.apache.commons.compress.archivers.zip.f0(808471376L);
    public static final org.apache.commons.compress.archivers.zip.f0 h = new org.apache.commons.compress.archivers.zip.f0(134630224L);
    public final long a;

    public f0(long j) {
        this.a = j;
    }

    public static byte[] b(long j) {
        byte[] bArr = new byte[4];
        g(j, bArr, 0);
        return bArr;
    }

    public static long e(byte[] bArr) {
        return f(bArr, 0);
    }

    public static long f(byte[] bArr, int i) {
        return Y20.f.f(bArr, i, 4);
    }

    public static void g(long j, byte[] bArr, int i) {
        Y20.f.j(bArr, j, i, 4);
    }

    public byte[] a() {
        return b(this.a);
    }

    public int c() {
        return (int) this.a;
    }

    public java.lang.Object clone() {
        try {
            return super.clone();
        } catch (java.lang.CloneNotSupportedException e2) {
            throw new java.lang.RuntimeException(e2);
        }
    }

    public long d() {
        return this.a;
    }

    public boolean equals(java.lang.Object obj) {
        return (obj instanceof org.apache.commons.compress.archivers.zip.f0) && this.a == ((org.apache.commons.compress.archivers.zip.f0) obj).d();
    }

    public void h(byte[] bArr, int i) {
        g(this.a, bArr, i);
    }

    public int hashCode() {
        return (int) this.a;
    }

    public java.lang.String toString() {
        return "ZipLong value: " + this.a;
    }

    public f0(int i) {
        this.a = i;
    }

    public f0(byte[] bArr) {
        this(bArr, 0);
    }

    public f0(byte[] bArr, int i) {
        this.a = f(bArr, i);
    }
}
