package G60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a extends java.io.BufferedInputStream {
    public static final int g = 32768;
    public final boolean a;
    public final int b;
    public long c;
    public long d;
    public int e;
    public boolean f;

    public a(java.io.InputStream inputStream, int i, int i2) {
        super(inputStream, i);
        this.d = 0L;
        F60.f.f(i2 >= 0);
        this.b = i2;
        this.e = i2;
        this.a = i2 != 0;
        this.c = java.lang.System.nanoTime();
    }

    public static G60.a d(java.io.InputStream inputStream, int i, int i2) {
        return inputStream instanceof G60.a ? (G60.a) inputStream : new G60.a(inputStream, i, i2);
    }

    public final boolean a() {
        return this.d != 0 && java.lang.System.nanoTime() - this.c > this.d;
    }

    public java.nio.ByteBuffer b(int i) throws java.io.IOException {
        F60.f.g(i >= 0, "maxSize must be 0 (unlimited) or larger");
        boolean z = i > 0;
        int i2 = 32768;
        if (z && i < 32768) {
            i2 = i;
        }
        byte[] bArr = new byte[i2];
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream(i2);
        while (true) {
            int i3 = read(bArr, 0, z ? java.lang.Math.min(i, i2) : i2);
            if (i3 == -1) {
                break;
            }
            if (z) {
                if (i3 >= i) {
                    byteArrayOutputStream.write(bArr, 0, i);
                    break;
                }
                i -= i3;
            }
            byteArrayOutputStream.write(bArr, 0, i3);
        }
        return java.nio.ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
    }

    public G60.a c(long j, long j2) {
        this.c = j;
        this.d = j2 * f50.U0.h;
        return this;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        int i3;
        if (this.f || (this.a && this.e <= 0)) {
            return -1;
        }
        if (java.lang.Thread.interrupted()) {
            this.f = true;
            return -1;
        }
        if (a()) {
            throw new java.net.SocketTimeoutException("Read timeout");
        }
        if (this.a && i2 > (i3 = this.e)) {
            i2 = i3;
        }
        try {
            int i4 = super.read(bArr, i, i2);
            this.e -= i4;
            return i4;
        } catch (java.net.SocketTimeoutException unused) {
            return 0;
        }
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws java.io.IOException {
        super.reset();
        this.e = this.b - ((java.io.BufferedInputStream) this).markpos;
    }
}
