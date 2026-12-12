package org.apache.commons.compress.archivers.zip;

/* renamed from: org.apache.commons.compress.archivers.zip.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1264k extends java.util.zip.InflaterInputStream implements Y20.s {
    public long a;
    public long b;

    public C1264k(java.io.InputStream inputStream) {
        super(inputStream);
    }

    @Override // Y20.s
    public long a() {
        return this.a;
    }

    @Override // Y20.s
    public long b() {
        return this.b;
    }

    @Override // java.util.zip.InflaterInputStream
    public void fill() throws java.io.IOException {
        super.fill();
        this.a += ((java.util.zip.InflaterInputStream) this).inf.getRemaining();
    }

    @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws java.io.IOException {
        int i = super.read();
        if (i > -1) {
            this.b++;
        }
        return i;
    }

    public C1264k(java.io.InputStream inputStream, java.util.zip.Inflater inflater) {
        super(inputStream, inflater);
    }

    public C1264k(java.io.InputStream inputStream, java.util.zip.Inflater inflater, int i) {
        super(inputStream, inflater, i);
    }

    @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        int i3 = super.read(bArr, i, i2);
        if (i3 > -1) {
            this.b += i3;
        }
        return i3;
    }
}
