package F20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a extends C20.b implements Y20.s {
    public static final int e = 120;
    public static final int f = 1;
    public static final int g = 94;
    public static final int h = 156;
    public static final int i = 218;
    public final Y20.m b;
    public final java.io.InputStream c;
    public final java.util.zip.Inflater d;

    public a(java.io.InputStream inputStream) {
        this(inputStream, new F20.c());
    }

    public static boolean g(byte[] bArr, int i2) {
        if (i2 <= 3 || bArr[0] != 120) {
            return false;
        }
        byte b = bArr[1];
        return b == 1 || b == 94 || b == -100 || b == -38;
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
        try {
            this.c.close();
        } finally {
            this.d.end();
        }
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        int i2 = this.c.read();
        c(i2 == -1 ? 0 : 1);
        return i2;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws java.io.IOException {
        return Y20.r.m(this.c, j);
    }

    public a(java.io.InputStream inputStream, F20.c cVar) {
        java.util.zip.Inflater inflater = new java.util.zip.Inflater(!cVar.d());
        this.d = inflater;
        Y20.m mVar = new Y20.m(inputStream);
        this.b = mVar;
        this.c = new java.util.zip.InflaterInputStream(mVar, inflater);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws java.io.IOException {
        if (i3 == 0) {
            return 0;
        }
        int i4 = this.c.read(bArr, i2, i3);
        c(i4);
        return i4;
    }
}
