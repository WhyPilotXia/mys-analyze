package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b implements java.io.Closeable {
    public static final int e = 63;
    public static final long[] f = new long[64];
    public final Y20.m a;
    public final java.nio.ByteOrder b;
    public long c;
    public int d;

    static {
        for (int i = 1; i <= 63; i++) {
            long[] jArr = f;
            jArr[i] = (jArr[i - 1] << 1) + 1;
        }
    }

    public b(java.io.InputStream inputStream, java.nio.ByteOrder byteOrder) {
        this.a = new Y20.m(inputStream);
        this.b = byteOrder;
    }

    public void a() {
        int i = this.d % 8;
        if (i > 0) {
            o(i);
        }
    }

    public long b() throws java.io.IOException {
        return this.d + (this.a.available() * 8);
    }

    public int c() {
        return this.d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.a.close();
    }

    public void d() {
        this.c = 0L;
        this.d = 0;
    }

    public final boolean e(int i) throws java.io.IOException {
        while (true) {
            int i2 = this.d;
            if (i2 >= i || i2 >= 57) {
                return false;
            }
            long j = this.a.read();
            if (j < 0) {
                return true;
            }
            if (this.b == java.nio.ByteOrder.LITTLE_ENDIAN) {
                this.c = (j << this.d) | this.c;
            } else {
                this.c = j | (this.c << 8);
            }
            this.d += 8;
        }
    }

    public long f() {
        return this.a.d();
    }

    public final long g(int i) throws java.io.IOException {
        long j;
        int i2 = i - this.d;
        int i3 = 8 - i2;
        long j2 = this.a.read();
        if (j2 < 0) {
            return j2;
        }
        if (this.b == java.nio.ByteOrder.LITTLE_ENDIAN) {
            long[] jArr = f;
            this.c = ((jArr[i2] & j2) << this.d) | this.c;
            j2 >>>= i2;
            j = jArr[i3];
        } else {
            long j3 = this.c << i2;
            this.c = j3;
            long[] jArr2 = f;
            this.c = j3 | ((j2 >>> i3) & jArr2[i2]);
            j = jArr2[i3];
        }
        long j4 = j2 & j;
        long j5 = this.c & f[i];
        this.c = j4;
        this.d = i3;
        return j5;
    }

    public long j(int i) throws java.io.IOException {
        if (i < 0 || i > 63) {
            throw new java.io.IOException("count must not be negative or greater than 63");
        }
        if (e(i)) {
            return -1L;
        }
        return this.d < i ? g(i) : o(i);
    }

    public final long o(int i) {
        long j;
        if (this.b == java.nio.ByteOrder.LITTLE_ENDIAN) {
            long j2 = this.c;
            j = f[i] & j2;
            this.c = j2 >>> i;
        } else {
            j = f[i] & (this.c >> (this.d - i));
        }
        this.d -= i;
        return j;
    }
}
