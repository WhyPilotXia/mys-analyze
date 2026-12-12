package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i0 extends java.io.OutputStream {
    public static final long h = 65536;
    public static final long i = 4294967295L;
    public java.io.OutputStream a;
    public java.io.File b;
    public final long c;
    public int d;
    public long e;
    public boolean f;
    public final byte[] g = new byte[1];

    public i0(java.io.File file, long j) throws java.io.IOException, java.lang.IllegalArgumentException {
        if (j < 65536 || j > 4294967295L) {
            throw new java.lang.IllegalArgumentException("zip split segment size should between 64K and 4,294,967,295");
        }
        this.b = file;
        this.c = j;
        this.a = java.nio.file.Files.newOutputStream(file.toPath(), new java.nio.file.OpenOption[0]);
        g();
    }

    public final java.io.File a(java.lang.Integer num) throws java.io.IOException {
        java.lang.String str;
        int iIntValue = num == null ? this.d + 2 : num.intValue();
        java.lang.String strA = Y20.o.a(this.b.getName());
        if (iIntValue <= 9) {
            str = ".z0" + iIntValue;
        } else {
            str = ".z" + iIntValue;
        }
        java.io.File file = new java.io.File(this.b.getParent(), strA + str);
        if (!file.exists()) {
            return file;
        }
        throw new java.io.IOException("split zip segment " + strA + str + " already exists");
    }

    public final void b() throws java.io.IOException {
        if (this.f) {
            throw new java.io.IOException("This archive has already been finished");
        }
        java.lang.String strA = Y20.o.a(this.b.getName());
        java.io.File file = new java.io.File(this.b.getParentFile(), strA + ".zip");
        this.a.close();
        if (this.b.renameTo(file)) {
            this.f = true;
            return;
        }
        throw new java.io.IOException("Failed to rename " + this.b + " to " + file);
    }

    public long c() {
        return this.e;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        if (this.f) {
            return;
        }
        b();
    }

    public int d() {
        return this.d;
    }

    public final void e() throws java.io.IOException {
        if (this.d == 0) {
            this.a.close();
            java.io.File fileA = a(1);
            if (!this.b.renameTo(fileA)) {
                throw new java.io.IOException("Failed to rename " + this.b + " to " + fileA);
            }
        }
        java.io.File fileA2 = a(null);
        this.a.close();
        this.a = java.nio.file.Files.newOutputStream(fileA2.toPath(), new java.nio.file.OpenOption[0]);
        this.e = 0L;
        this.b = fileA2;
        this.d++;
    }

    public void f(long j) throws java.io.IOException, java.lang.IllegalArgumentException {
        long j2 = this.c;
        if (j > j2) {
            throw new java.lang.IllegalArgumentException("The unsplittable content size is bigger than the split segment size");
        }
        if (j2 - this.e < j) {
            e();
        }
    }

    public final void g() throws java.io.IOException {
        this.a.write(org.apache.commons.compress.archivers.zip.V.y2);
        this.e += r1.length;
    }

    @Override // java.io.OutputStream
    public void write(int i2) throws java.io.IOException {
        byte[] bArr = this.g;
        bArr[0] = (byte) (i2 & 255);
        write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws java.io.IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i2, int i3) throws java.io.IOException {
        if (i3 <= 0) {
            return;
        }
        long j = this.e;
        long j2 = this.c;
        if (j >= j2) {
            e();
            write(bArr, i2, i3);
            return;
        }
        long j3 = i3;
        if (j + j3 > j2) {
            int i4 = ((int) j2) - ((int) j);
            write(bArr, i2, i4);
            e();
            write(bArr, i2 + i4, i3 - i4);
            return;
        }
        this.a.write(bArr, i2, i3);
        this.e += j3;
    }
}
