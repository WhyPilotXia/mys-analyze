package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class P0 {
    public static final int a = 8192;

    public class a extends java.util.zip.InflaterInputStream {
        public long a;
        public final /* synthetic */ e60.M b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(java.io.InputStream inputStream, java.util.zip.Inflater inflater, long j, e60.M m) {
            super(inputStream, inflater);
            this.b = m;
            this.a = j;
        }

        @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            try {
                if (this.a <= 0) {
                    U50.P0.b(((java.util.zip.InflaterInputStream) this).in, ((java.util.zip.InflaterInputStream) this).inf, this.b, new byte[64]);
                }
            } finally {
                e60.H.c(((java.util.zip.InflaterInputStream) this).inf);
                super.close();
            }
        }

        @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
            try {
                int i3 = super.read(bArr, i, i2);
                if (i3 > 0) {
                    this.a -= i3;
                }
                return i3;
            } catch (java.util.zip.ZipException e) {
                H50.C0247h c0247h = new H50.C0247h(this.b, P50.a.d().L1);
                c0247h.initCause(e);
                throw c0247h;
            }
        }
    }

    public static final class b extends e60.U {
        public final int a;
        public final long b;
        public final java.io.File c;
        public final e60.M d;
        public final U50.AbstractC0395j e;

        public b(int i, long j, java.io.File file, e60.AbstractC0782b abstractC0782b, U50.AbstractC0395j abstractC0395j) {
            this.a = i;
            this.b = j;
            this.c = file;
            this.d = abstractC0782b.e();
            this.e = abstractC0395j;
        }

        @Override // e60.U
        public byte[] e() throws H50.C0257s {
            throw new H50.C0257s(this.d);
        }

        @Override // e60.U
        public long g() {
            return this.b;
        }

        @Override // e60.U
        public int h() {
            return this.a;
        }

        @Override // e60.U
        public boolean i() {
            return true;
        }

        @Override // e60.U
        public e60.W j() throws java.lang.Throwable {
            try {
                java.io.BufferedInputStream bufferedInputStreamA = U50.P0.a(new java.io.FileInputStream(this.c));
                boolean z = false;
                try {
                    byte[] bArr = new byte[64];
                    bufferedInputStreamA.mark(20);
                    v60.A.c(bufferedInputStreamA, bArr, 0, 2);
                    if (U50.P0.f(bArr)) {
                        bufferedInputStreamA.reset();
                        bufferedInputStreamA = U50.P0.a(U50.P0.d(bufferedInputStreamA, this.b, this.d));
                        while (bufferedInputStreamA.read() > 0) {
                        }
                    } else {
                        U50.P0.i(bufferedInputStreamA, bArr, 2, 18);
                        int i = bArr[0] & v60.C1740a.b;
                        int i2 = 1;
                        while ((i & 128) != 0) {
                            int i3 = i2 + 1;
                            int i4 = bArr[i2] & v60.C1740a.b;
                            i2 = i3;
                            i = i4;
                        }
                        bufferedInputStreamA.reset();
                        v60.A.k(bufferedInputStreamA, i2);
                        bufferedInputStreamA = U50.P0.a(U50.P0.d(bufferedInputStreamA, this.b, this.d));
                    }
                    try {
                        return new e60.W.a(this.a, this.b, bufferedInputStreamA);
                    } catch (java.lang.Throwable th) {
                        th = th;
                        z = true;
                        if (!z) {
                            bufferedInputStreamA.close();
                        }
                        throw th;
                    }
                } catch (java.lang.Throwable th2) {
                    th = th2;
                }
            } catch (java.io.FileNotFoundException e) {
                if (this.c.exists()) {
                    throw e;
                }
                return this.e.i(this.d, this.a).j();
            }
        }
    }

    public static java.io.BufferedInputStream a(java.io.InputStream inputStream) {
        return new java.io.BufferedInputStream(inputStream, 8192);
    }

    public static void b(java.io.InputStream inputStream, java.util.zip.Inflater inflater, e60.AbstractC0782b abstractC0782b, byte[] bArr) throws java.io.IOException {
        while (inflater.inflate(bArr) == 0) {
            try {
                if (inflater.finished()) {
                    if (inflater.getRemaining() != 0 || inputStream.read() != -1) {
                        throw new H50.C0247h(abstractC0782b, P50.a.d().L1);
                    }
                    return;
                } else {
                    if (!inflater.needsInput()) {
                        throw new H50.C0247h(abstractC0782b, P50.a.d().L1);
                    }
                    int i = inputStream.read(bArr);
                    if (i <= 0) {
                        throw new H50.C0247h(abstractC0782b, P50.a.d().L1);
                    }
                    inflater.setInput(bArr, 0, i);
                }
            } catch (java.util.zip.DataFormatException e) {
                H50.C0247h c0247h = new H50.C0247h(abstractC0782b, P50.a.d().L1);
                c0247h.initCause(e);
                throw c0247h;
            }
        }
        throw new H50.C0247h(abstractC0782b, P50.a.d().P1);
    }

    public static long c(java.io.InputStream inputStream, e60.AbstractC0782b abstractC0782b, U50.X0 x0) throws java.io.IOException {
        try {
            java.io.BufferedInputStream bufferedInputStreamA = a(inputStream);
            bufferedInputStreamA.mark(20);
            byte[] bArr = new byte[64];
            v60.A.c(bufferedInputStreamA, bArr, 0, 2);
            if (f(bArr)) {
                bufferedInputStreamA.reset();
                if (i(e(bufferedInputStreamA, x0.w0()), bArr, 0, 64) < 5) {
                    throw new H50.C0247h(abstractC0782b, P50.a.d().v2);
                }
                v60.H h = new v60.H();
                e60.C0805v.a(abstractC0782b, bArr, (byte) 32, h);
                long jG = v60.O.G(bArr, h.a, h);
                if (jG >= 0) {
                    return jG;
                }
                throw new H50.C0247h(abstractC0782b, P50.a.d().s2);
            }
            i(bufferedInputStreamA, bArr, 2, 18);
            byte b2 = bArr[0];
            int i = b2 & v60.C1740a.b;
            long j = b2 & 15;
            int i2 = 1;
            int i3 = 4;
            while ((i & 128) != 0) {
                int i4 = i2 + 1;
                int i5 = bArr[i2] & v60.C1740a.b;
                j += (r7 & 127) << i3;
                i3 += 7;
                i2 = i4;
                i = i5;
            }
            return j;
        } catch (java.util.zip.ZipException e) {
            H50.C0247h c0247h = new H50.C0247h(abstractC0782b, P50.a.d().L1);
            c0247h.initCause(e);
            throw c0247h;
        }
    }

    public static java.io.InputStream d(java.io.InputStream inputStream, long j, e60.M m) {
        return new U50.P0.a(inputStream, e60.H.a(), j, m);
    }

    public static java.util.zip.InflaterInputStream e(java.io.InputStream inputStream, java.util.zip.Inflater inflater) {
        return new java.util.zip.InflaterInputStream(inputStream, inflater, 8192);
    }

    public static boolean f(byte[] bArr) {
        byte b2 = bArr[0];
        int i = b2 & v60.C1740a.b;
        if ((b2 & 143) == 8) {
            if (((bArr[1] & v60.C1740a.b) | (i << 8)) % 31 == 0) {
                return true;
            }
        }
        return false;
    }

    public static e60.U g(java.io.InputStream inputStream, java.io.File file, e60.AbstractC0782b abstractC0782b, U50.X0 x0) throws java.io.IOException {
        try {
            java.io.BufferedInputStream bufferedInputStreamA = a(inputStream);
            bufferedInputStreamA.mark(20);
            byte[] bArr = new byte[64];
            int i = 2;
            int i2 = 0;
            v60.A.c(bufferedInputStreamA, bArr, 0, 2);
            if (f(bArr)) {
                bufferedInputStreamA.reset();
                java.util.zip.Inflater inflaterW0 = x0.w0();
                java.util.zip.InflaterInputStream inflaterInputStreamE = e(bufferedInputStreamA, inflaterW0);
                int i3 = i(inflaterInputStreamE, bArr, 0, 64);
                if (i3 < 5) {
                    throw new H50.C0247h(abstractC0782b, P50.a.d().v2);
                }
                v60.H h = new v60.H();
                int iA = e60.C0805v.a(abstractC0782b, bArr, (byte) 32, h);
                long jG = v60.O.G(bArr, h.a, h);
                if (jG < 0) {
                    throw new H50.C0247h(abstractC0782b, P50.a.d().s2);
                }
                int i4 = h.a;
                h.a = i4 + 1;
                if (bArr[i4] != 0) {
                    throw new H50.C0247h(abstractC0782b, P50.a.d().O1);
                }
                if (file == null && 2147483647L < jG) {
                    H50.C0257s.a aVar = new H50.C0257s.a();
                    aVar.c(abstractC0782b);
                    throw aVar;
                }
                if (jG >= x0.z() && file != null) {
                    return new U50.P0.b(iA, jG, file, abstractC0782b, x0.h);
                }
                int i5 = (int) jG;
                byte[] bArr2 = new byte[i5];
                int i6 = h.a;
                int i7 = i3 - i6;
                if (i7 > 0) {
                    java.lang.System.arraycopy(bArr, i6, bArr2, 0, i7);
                }
                v60.A.c(inflaterInputStreamE, bArr2, i7, i5 - i7);
                b(bufferedInputStreamA, inflaterW0, abstractC0782b, bArr);
                return new e60.U.b(iA, bArr2);
            }
            i(bufferedInputStreamA, bArr, 2, 18);
            byte b2 = bArr[0];
            int i8 = b2 & v60.C1740a.b;
            int i9 = (i8 >> 4) & 7;
            long j = b2 & 15;
            int i10 = 4;
            int i11 = 4;
            int i12 = 1;
            while ((i8 & 128) != 0) {
                int i13 = i12 + 1;
                int i14 = bArr[i12] & v60.C1740a.b;
                j += (r14 & 127) << i11;
                i11 += 7;
                i12 = i13;
                i = 2;
                i2 = 0;
                i8 = i14;
                i10 = 4;
            }
            if (i9 != 1 && i9 != i && i9 != 3 && i9 != i10) {
                throw new H50.C0247h(abstractC0782b, P50.a.d().i2);
            }
            if (file == null && 2147483647L < j) {
                H50.C0257s.a aVar2 = new H50.C0257s.a();
                aVar2.c(abstractC0782b);
                throw aVar2;
            }
            if (j >= x0.z() && file != null) {
                return new U50.P0.b(i9, j, file, abstractC0782b, x0.h);
            }
            bufferedInputStreamA.reset();
            v60.A.k(bufferedInputStreamA, i12);
            java.util.zip.Inflater inflaterW02 = x0.w0();
            int i15 = (int) j;
            byte[] bArr3 = new byte[i15];
            v60.A.c(e(bufferedInputStreamA, inflaterW02), bArr3, i2, i15);
            b(bufferedInputStreamA, inflaterW02, abstractC0782b, bArr);
            return new e60.U.b(i9, bArr3);
        } catch (java.util.zip.ZipException e) {
            H50.C0247h c0247h = new H50.C0247h(abstractC0782b, P50.a.d().L1);
            c0247h.initCause(e);
            throw c0247h;
        }
    }

    public static e60.U h(byte[] bArr, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        try {
            U50.X0 x0 = new U50.X0(null);
            try {
                return g(new java.io.ByteArrayInputStream(bArr), null, abstractC0782b, x0);
            } finally {
                x0.close();
            }
        } finally {
        }
    }

    public static int i(java.io.InputStream inputStream, byte[] bArr, int i, int i2) throws java.io.IOException {
        int i3 = 0;
        while (i2 > 0) {
            int i4 = inputStream.read(bArr, i, i2);
            if (i4 < 0) {
                break;
            }
            i3 += i4;
            i += i4;
            i2 -= i4;
        }
        return i3;
    }
}
