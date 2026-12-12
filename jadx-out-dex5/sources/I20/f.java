package I20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f extends C20.c {
    public static final byte[] k = new byte[4];
    public final byte[] a;
    public final byte[] b;
    public final java.io.OutputStream c;
    public final I20.f.b d;
    public boolean e;
    public int f;
    public final I20.g g;
    public final I20.g h;
    public final byte[] i;
    public int j;

    public enum a {
        K64(65536, 4),
        K256(x60.c.s, 5),
        M1(1048576, 6),
        M4(x60.c.w, 7);

        private final int index;
        private final int size;

        a(int i, int i2) {
            this.size = i;
            this.index = i2;
        }

        public int getIndex() {
            return this.index;
        }

        public int getSize() {
            return this.size;
        }
    }

    public static class b {
        public static final I20.f.b f = new I20.f.b(I20.f.a.M4, true, false, false);
        public final I20.f.a a;
        public final boolean b;
        public final boolean c;
        public final boolean d;
        public final J20.d e;

        public b(I20.f.a aVar) {
            this(aVar, true, false, false);
        }

        public java.lang.String toString() {
            return "LZ4 Parameters with BlockSize " + this.a + ", withContentChecksum " + this.b + ", withBlockChecksum " + this.c + ", withBlockDependency " + this.d;
        }

        public b(I20.f.a aVar, J20.d dVar) {
            this(aVar, true, false, false, dVar);
        }

        public b(I20.f.a aVar, boolean z, boolean z2, boolean z3) {
            this(aVar, z, z2, z3, I20.c.g().a());
        }

        public b(I20.f.a aVar, boolean z, boolean z2, boolean z3, J20.d dVar) {
            this.a = aVar;
            this.b = z;
            this.c = z2;
            this.d = z3;
            this.e = dVar;
        }
    }

    public f(java.io.OutputStream outputStream) throws java.io.IOException {
        this(outputStream, I20.f.b.f);
    }

    private void a(byte[] bArr, int i, int i2) {
        int iMin = java.lang.Math.min(i2, this.i.length);
        if (iMin > 0) {
            byte[] bArr2 = this.i;
            int length = bArr2.length - iMin;
            if (length > 0) {
                java.lang.System.arraycopy(bArr2, iMin, bArr2, 0, length);
            }
            java.lang.System.arraycopy(bArr, i, this.i, length, iMin);
            this.j = java.lang.Math.min(this.j + iMin, this.i.length);
        }
    }

    private void e() throws java.io.IOException {
        this.c.write(k);
        if (this.d.b) {
            Y20.f.i(this.c, this.g.getValue(), 4);
        }
    }

    public void b() throws java.io.IOException {
        if (this.e) {
            return;
        }
        if (this.f > 0) {
            c();
        }
        e();
        this.e = true;
    }

    public final void c() throws java.io.IOException {
        boolean z = this.d.d;
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        I20.c cVar = new I20.c(byteArrayOutputStream, this.d.e);
        if (z) {
            try {
                byte[] bArr = this.i;
                int length = bArr.length;
                int i = this.j;
                cVar.w(bArr, length - i, i);
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    try {
                        cVar.close();
                    } catch (java.lang.Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
        cVar.write(this.b, 0, this.f);
        cVar.close();
        if (z) {
            a(this.b, 0, this.f);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray.length > this.f) {
            Y20.f.i(this.c, Integer.MIN_VALUE | r2, 4);
            this.c.write(this.b, 0, this.f);
            if (this.d.c) {
                this.h.update(this.b, 0, this.f);
            }
        } else {
            Y20.f.i(this.c, byteArray.length, 4);
            this.c.write(byteArray);
            if (this.d.c) {
                this.h.update(byteArray, 0, byteArray.length);
            }
        }
        if (this.d.c) {
            Y20.f.i(this.c, this.h.getValue(), 4);
            this.h.reset();
        }
        this.f = 0;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        try {
            b();
        } finally {
            this.c.close();
        }
    }

    public final void d() throws java.io.IOException {
        int i = !this.d.d ? 96 : 64;
        if (this.d.b) {
            i |= 4;
        }
        if (this.d.c) {
            i |= 16;
        }
        this.c.write(i);
        this.g.update(i);
        int index = (this.d.a.getIndex() << 4) & I20.e.y;
        this.c.write(index);
        this.g.update(index);
        this.c.write((int) ((this.g.getValue() >> 8) & 255));
        this.g.reset();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        byte[] bArr = this.a;
        bArr[0] = (byte) (i & 255);
        write(bArr);
    }

    public f(java.io.OutputStream outputStream, I20.f.b bVar) throws java.io.IOException {
        this.a = new byte[1];
        this.g = new I20.g();
        this.d = bVar;
        this.b = new byte[bVar.a.getSize()];
        this.c = outputStream;
        this.h = bVar.c ? new I20.g() : null;
        outputStream.write(I20.e.p);
        d();
        this.i = bVar.d ? new byte[65536] : null;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (this.d.b) {
            this.g.update(bArr, i, i2);
        }
        int length = this.b.length;
        if (this.f + i2 > length) {
            c();
            while (i2 > length) {
                java.lang.System.arraycopy(bArr, i, this.b, 0, length);
                i += length;
                i2 -= length;
                this.f = length;
                c();
            }
        }
        java.lang.System.arraycopy(bArr, i, this.b, this.f, i2);
        this.f += i2;
    }
}
