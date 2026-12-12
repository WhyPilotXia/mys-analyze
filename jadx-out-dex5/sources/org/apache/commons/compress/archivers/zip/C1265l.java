package org.apache.commons.compress.archivers.zip;

/* renamed from: org.apache.commons.compress.archivers.zip.l, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1265l implements org.apache.commons.compress.archivers.zip.a0 {
    public static final org.apache.commons.compress.archivers.zip.h0 a = new org.apache.commons.compress.archivers.zip.h0(51966);
    public static final org.apache.commons.compress.archivers.zip.h0 b = new org.apache.commons.compress.archivers.zip.h0(0);
    public static final org.apache.commons.compress.archivers.zip.C1265l c = new org.apache.commons.compress.archivers.zip.C1265l();

    public static org.apache.commons.compress.archivers.zip.C1265l h() {
        return c;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] a() {
        return Y20.f.a;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void b(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
        g(bArr, i, i2);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 c() {
        return b;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 d() {
        return a;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] e() {
        return Y20.f.a;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 f() {
        return b;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void g(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
        if (i2 != 0) {
            throw new java.util.zip.ZipException("JarMarker doesn't expect any data");
        }
    }
}
