package org.apache.commons.compress.archivers.dump;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k extends java.io.FilterInputStream {
    public static final int g = 1024;
    public byte[] a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public long f;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[org.apache.commons.compress.archivers.dump.b.a.values().length];
            a = iArr;
            try {
                iArr[org.apache.commons.compress.archivers.dump.b.a.ZLIB.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[org.apache.commons.compress.archivers.dump.b.a.BZLIB.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[org.apache.commons.compress.archivers.dump.b.a.LZO.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
        }
    }

    public k(java.io.InputStream inputStream) {
        super(inputStream);
        this.a = new byte[1024];
        this.b = -1;
        this.c = 1024;
        this.d = 1024;
    }

    public long a() {
        return this.f;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws java.io.IOException {
        int i = this.d;
        int i2 = this.c;
        return i < i2 ? i2 - i : ((java.io.FilterInputStream) this).in.available();
    }

    public byte[] b() throws java.io.IOException {
        if (this.d == this.c) {
            try {
                c(true);
            } catch (org.apache.commons.compress.archivers.dump.j unused) {
                return null;
            }
        }
        byte[] bArr = new byte[1024];
        java.lang.System.arraycopy(this.a, this.d, bArr, 0, 1024);
        return bArr;
    }

    public final void c(boolean z) throws java.io.IOException {
        if (((java.io.FilterInputStream) this).in == null) {
            throw new java.io.IOException("Input buffer is closed");
        }
        if (!this.e || this.b == -1) {
            d(this.a, 0, this.c);
            this.f += this.c;
        } else {
            d(this.a, 0, 4);
            this.f += 4;
            int iC = org.apache.commons.compress.archivers.dump.h.c(this.a, 0);
            if ((iC & 1) == 1) {
                int i = iC >> 1;
                int i2 = (iC >> 4) & 268435455;
                byte[] bArrE = e(i2);
                this.f += i2;
                if (z) {
                    int i3 = org.apache.commons.compress.archivers.dump.k.a.a[org.apache.commons.compress.archivers.dump.b.a.find(i & 3).ordinal()];
                    if (i3 != 1) {
                        if (i3 == 2) {
                            throw new org.apache.commons.compress.archivers.dump.m("BZLIB2");
                        }
                        if (i3 == 3) {
                            throw new org.apache.commons.compress.archivers.dump.m("LZO");
                        }
                        throw new org.apache.commons.compress.archivers.dump.m();
                    }
                    java.util.zip.Inflater inflater = new java.util.zip.Inflater();
                    try {
                        try {
                            inflater.setInput(bArrE, 0, bArrE.length);
                            if (inflater.inflate(this.a) != this.c) {
                                throw new org.apache.commons.compress.archivers.dump.j();
                            }
                        } catch (java.util.zip.DataFormatException e) {
                            throw new org.apache.commons.compress.archivers.dump.d("Bad data", e);
                        }
                    } finally {
                        inflater.end();
                    }
                } else {
                    java.util.Arrays.fill(this.a, (byte) 0);
                }
            } else {
                d(this.a, 0, this.c);
                this.f += this.c;
            }
        }
        this.b++;
        this.d = 0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        if (((java.io.FilterInputStream) this).in == null || ((java.io.FilterInputStream) this).in == java.lang.System.in) {
            return;
        }
        ((java.io.FilterInputStream) this).in.close();
    }

    public final void d(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (Y20.r.i(((java.io.FilterInputStream) this).in, bArr, i, i2) < i2) {
            throw new org.apache.commons.compress.archivers.dump.j();
        }
    }

    public final byte[] e(int i) throws java.io.IOException {
        byte[] bArrK = Y20.r.k(((java.io.FilterInputStream) this).in, i);
        if (bArrK.length >= i) {
            return bArrK;
        }
        throw new org.apache.commons.compress.archivers.dump.j();
    }

    public byte[] f() throws java.io.IOException {
        byte[] bArr = new byte[1024];
        if (-1 != read(bArr, 0, 1024)) {
            return bArr;
        }
        throw new org.apache.commons.compress.archivers.dump.j();
    }

    public void g(int i, boolean z) throws java.io.IOException {
        this.e = z;
        if (i < 1) {
            throw new java.io.IOException("Block with " + i + " records found, must be at least 1");
        }
        int i2 = i * 1024;
        this.c = i2;
        byte[] bArr = this.a;
        byte[] bArr2 = new byte[i2];
        this.a = bArr2;
        java.lang.System.arraycopy(bArr, 0, bArr2, 0, 1024);
        d(this.a, 1024, this.c - 1024);
        this.b = 0;
        this.d = 1024;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws java.io.IOException {
        throw new java.lang.IllegalArgumentException("All reads must be multiple of record size (1024 bytes.");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws java.io.IOException {
        long j2 = 0;
        if (j % e60.r.e != 0) {
            throw new java.lang.IllegalArgumentException("All reads must be multiple of record size (1024 bytes.");
        }
        while (j2 < j) {
            int i = this.d;
            int i2 = this.c;
            if (i == i2) {
                try {
                    c(j - j2 < ((long) i2));
                } catch (org.apache.commons.compress.archivers.dump.j unused) {
                    return -1L;
                }
            }
            int i3 = this.d;
            long j3 = j - j2;
            long j4 = i3 + j3;
            int i4 = this.c;
            if (j4 > i4) {
                j3 = i4 - i3;
            }
            this.d = (int) (i3 + j3);
            j2 += j3;
        }
        return j2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        int i3 = 0;
        if (i2 == 0) {
            return 0;
        }
        if (i2 % 1024 != 0) {
            throw new java.lang.IllegalArgumentException("All reads must be multiple of record size (1024 bytes.");
        }
        while (i3 < i2) {
            if (this.d == this.c) {
                try {
                    c(true);
                } catch (org.apache.commons.compress.archivers.dump.j unused) {
                    return -1;
                }
            }
            int i4 = this.d;
            int i5 = i2 - i3;
            int i6 = i4 + i5;
            int i7 = this.c;
            if (i6 > i7) {
                i5 = i7 - i4;
            }
            java.lang.System.arraycopy(this.a, i4, bArr, i, i5);
            this.d += i5;
            i3 += i5;
            i += i5;
        }
        return i3;
    }
}
