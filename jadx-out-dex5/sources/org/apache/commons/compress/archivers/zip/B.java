package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class B implements org.apache.commons.compress.archivers.zip.a0 {
    public org.apache.commons.compress.archivers.zip.h0 a;
    public byte[] b;
    public byte[] c;

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] a() {
        byte[] bArr = this.c;
        return bArr != null ? org.apache.commons.compress.archivers.zip.k0.f(bArr) : e();
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void b(byte[] bArr, int i, int i2) {
        byte[] bArrCopyOfRange = java.util.Arrays.copyOfRange(bArr, i, i2 + i);
        h(bArrCopyOfRange);
        if (this.b == null) {
            j(bArrCopyOfRange);
        }
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 c() {
        byte[] bArr = this.b;
        return new org.apache.commons.compress.archivers.zip.h0(bArr != null ? bArr.length : 0);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 d() {
        return this.a;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] e() {
        return org.apache.commons.compress.archivers.zip.k0.f(this.b);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 f() {
        return this.c != null ? new org.apache.commons.compress.archivers.zip.h0(this.c.length) : c();
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void g(byte[] bArr, int i, int i2) {
        j(java.util.Arrays.copyOfRange(bArr, i, i2 + i));
    }

    public void h(byte[] bArr) {
        this.c = org.apache.commons.compress.archivers.zip.k0.f(bArr);
    }

    public void i(org.apache.commons.compress.archivers.zip.h0 h0Var) {
        this.a = h0Var;
    }

    public void j(byte[] bArr) {
        this.b = org.apache.commons.compress.archivers.zip.k0.f(bArr);
    }
}
