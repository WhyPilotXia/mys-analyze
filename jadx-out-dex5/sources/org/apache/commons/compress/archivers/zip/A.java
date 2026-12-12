package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class A implements org.apache.commons.compress.archivers.zip.a0 {
    public static final org.apache.commons.compress.archivers.zip.h0 c = new org.apache.commons.compress.archivers.zip.h0(44225);
    public byte[] a;
    public byte[] b;

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] a() {
        byte[] bArr = this.b;
        return bArr == null ? e() : org.apache.commons.compress.archivers.zip.k0.f(bArr);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void b(byte[] bArr, int i, int i2) {
        this.b = java.util.Arrays.copyOfRange(bArr, i, i + i2);
        if (this.a == null) {
            g(bArr, i, i2);
        }
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 c() {
        byte[] bArr = this.a;
        return new org.apache.commons.compress.archivers.zip.h0(bArr == null ? 0 : bArr.length);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 d() {
        return c;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] e() {
        return org.apache.commons.compress.archivers.zip.k0.f(this.a);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 f() {
        return this.b == null ? c() : new org.apache.commons.compress.archivers.zip.h0(this.b.length);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void g(byte[] bArr, int i, int i2) {
        this.a = java.util.Arrays.copyOfRange(bArr, i, i2 + i);
    }
}
