package O20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a extends C20.b implements Y20.s {
    public final Y20.m b;
    public final java.io.InputStream c;

    public a(java.io.InputStream inputStream) throws java.io.IOException {
        this(inputStream, false);
    }

    public static boolean g(byte[] bArr, int i) {
        if (i < org.tukaani.xz.XZ.HEADER_MAGIC.length) {
            return false;
        }
        for (int i2 = 0; i2 < org.tukaani.xz.XZ.HEADER_MAGIC.length; i2++) {
            if (bArr[i2] != org.tukaani.xz.XZ.HEADER_MAGIC[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // Y20.s
    public long a() {
        return this.b.d();
    }

    @Override // java.io.InputStream
    public int available() throws java.io.IOException {
        return this.c.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.c.close();
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        try {
            int i = this.c.read();
            int i2 = -1;
            if (i != -1) {
                i2 = 1;
            }
            c(i2);
            return i;
        } catch (org.tukaani.xz.MemoryLimitException e) {
            throw new s20.C1542a(e.getMemoryNeeded(), e.getMemoryLimit(), e);
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) throws java.io.IOException {
        try {
            return Y20.r.m(this.c, j);
        } catch (org.tukaani.xz.MemoryLimitException e) {
            throw new s20.C1542a(e.getMemoryNeeded(), e.getMemoryLimit(), e);
        }
    }

    public a(java.io.InputStream inputStream, boolean z) throws java.io.IOException {
        this(inputStream, z, -1);
    }

    public a(java.io.InputStream inputStream, boolean z, int i) throws java.io.IOException {
        Y20.m mVar = new Y20.m(inputStream);
        this.b = mVar;
        if (z) {
            this.c = new org.tukaani.xz.XZInputStream(mVar, i);
        } else {
            this.c = new org.tukaani.xz.SingleXZInputStream(mVar, i);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 == 0) {
            return 0;
        }
        try {
            int i3 = this.c.read(bArr, i, i2);
            c(i3);
            return i3;
        } catch (org.tukaani.xz.MemoryLimitException e) {
            throw new s20.C1542a(e.getMemoryNeeded(), e.getMemoryLimit(), e);
        }
    }
}
