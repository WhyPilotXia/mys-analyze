package N20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c extends C20.c {
    public static final int h = 65536;
    public final java.io.OutputStream a;
    public final J20.d b;
    public final N20.e c;
    public final byte[] d;
    public final byte[] e;
    public int f;
    public final Y20.f.a g;

    public c(java.io.OutputStream outputStream) throws java.io.IOException {
        this(outputStream, N20.h.b(32768).a());
    }

    public static long c(long j) {
        return (((j << 17) | (j >> 15)) + N20.b.o) & 4294967295L;
    }

    public void a() throws java.io.IOException {
        if (this.f > 0) {
            b();
        }
    }

    public final void b() throws java.io.IOException {
        this.a.write(0);
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        N20.h hVar = new N20.h(byteArrayOutputStream, this.f, this.b);
        try {
            hVar.write(this.e, 0, this.f);
            hVar.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            e(3, byteArray.length + 4);
            d();
            this.a.write(byteArray);
            this.f = 0;
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                try {
                    hVar.close();
                } catch (java.lang.Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        try {
            a();
        } finally {
            this.a.close();
        }
    }

    public final void d() throws java.io.IOException {
        this.c.update(this.e, 0, this.f);
        e(4, c(this.c.getValue()));
        this.c.reset();
    }

    public final void e(int i, long j) throws java.io.IOException {
        Y20.f.g(this.g, j, i);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        byte[] bArr = this.d;
        bArr[0] = (byte) (i & 255);
        write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (this.f + i2 > 65536) {
            b();
            while (i2 > 65536) {
                java.lang.System.arraycopy(bArr, i, this.e, 0, 65536);
                i += 65536;
                i2 -= 65536;
                this.f = 65536;
                b();
            }
        }
        java.lang.System.arraycopy(bArr, i, this.e, this.f, i2);
        this.f += i2;
    }

    public c(java.io.OutputStream outputStream, J20.d dVar) throws java.io.IOException {
        this.c = new N20.e();
        this.d = new byte[1];
        this.e = new byte[65536];
        this.a = outputStream;
        this.b = dVar;
        this.g = new Y20.f.d(outputStream);
        outputStream.write(N20.b.w);
    }
}
