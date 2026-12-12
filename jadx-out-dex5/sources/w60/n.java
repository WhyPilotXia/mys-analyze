package w60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class n extends java.io.FilterInputStream {
    public long a;
    public final long b;
    public long c;

    public n(java.io.InputStream inputStream, long j) {
        super(inputStream);
        this.c = -1L;
        this.a = j;
        this.b = j;
    }

    public abstract void a() throws java.io.IOException;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws java.io.IOException {
        return (int) java.lang.Math.min(((java.io.FilterInputStream) this).in.available(), this.a);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        ((java.io.FilterInputStream) this).in.mark(i);
        this.c = this.a;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws java.io.IOException {
        if (this.a == 0) {
            if (((java.io.FilterInputStream) this).in.available() == 0) {
                return -1;
            }
            a();
        }
        int i = ((java.io.FilterInputStream) this).in.read();
        if (i != -1) {
            this.a--;
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws java.io.IOException {
        if (!((java.io.FilterInputStream) this).in.markSupported()) {
            throw new java.io.IOException(P50.a.d().od);
        }
        if (this.c == -1) {
            throw new java.io.IOException(P50.a.d().hd);
        }
        ((java.io.FilterInputStream) this).in.reset();
        this.a = this.c;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws java.io.IOException {
        long jSkip = ((java.io.FilterInputStream) this).in.skip(java.lang.Math.min(j, this.a));
        this.a -= jSkip;
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (this.a == 0) {
            if (((java.io.FilterInputStream) this).in.available() == 0) {
                return -1;
            }
            a();
        }
        int i3 = ((java.io.FilterInputStream) this).in.read(bArr, i, (int) java.lang.Math.min(i2, this.a));
        if (i3 != -1) {
            this.a -= i3;
        }
        return i3;
    }
}
