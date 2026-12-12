package org.apache.commons.compress.archivers.zip;

/* renamed from: org.apache.commons.compress.archivers.zip.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1254a implements org.apache.commons.compress.archivers.zip.a0 {
    public long a;
    public byte[] b;
    public byte[] c;

    public AbstractC1254a() {
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] a() {
        if (this.c == null) {
            h();
        }
        byte[] bArr = this.c;
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        java.lang.System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void b(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
        g(bArr, i, i2);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 c() {
        return f();
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] e() {
        return a();
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 f() {
        if (this.c == null) {
            h();
        }
        byte[] bArr = this.c;
        return new org.apache.commons.compress.archivers.zip.h0(bArr != null ? bArr.length : 0);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void g(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
        if (i2 < 5) {
            throw new java.util.zip.ZipException("UniCode path extra data must have at least 5 bytes.");
        }
        byte b = bArr[i];
        if (b != 1) {
            throw new java.util.zip.ZipException("Unsupported version [" + ((int) b) + "] for UniCode path extra data.");
        }
        this.a = org.apache.commons.compress.archivers.zip.f0.f(bArr, i + 1);
        int i3 = i2 - 5;
        byte[] bArr2 = new byte[i3];
        this.b = bArr2;
        java.lang.System.arraycopy(bArr, i + 5, bArr2, 0, i3);
        this.c = null;
    }

    public final void h() {
        byte[] bArr = this.b;
        if (bArr == null) {
            return;
        }
        byte[] bArr2 = new byte[bArr.length + 5];
        this.c = bArr2;
        bArr2[0] = 1;
        java.lang.System.arraycopy(org.apache.commons.compress.archivers.zip.f0.b(this.a), 0, this.c, 1, 4);
        byte[] bArr3 = this.b;
        java.lang.System.arraycopy(bArr3, 0, this.c, 5, bArr3.length);
    }

    public long i() {
        return this.a;
    }

    public byte[] j() {
        byte[] bArr = this.b;
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        java.lang.System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public void k(long j) {
        this.a = j;
        this.c = null;
    }

    public void l(byte[] bArr) {
        if (bArr != null) {
            byte[] bArr2 = new byte[bArr.length];
            this.b = bArr2;
            java.lang.System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        } else {
            this.b = null;
        }
        this.c = null;
    }

    public AbstractC1254a(java.lang.String str, byte[] bArr, int i, int i2) {
        java.util.zip.CRC32 crc32 = new java.util.zip.CRC32();
        crc32.update(bArr, i, i2);
        this.a = crc32.getValue();
        this.b = str.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public AbstractC1254a(java.lang.String str, byte[] bArr) {
        this(str, bArr, 0, bArr.length);
    }
}
