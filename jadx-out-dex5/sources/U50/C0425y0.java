package U50;

/* renamed from: U50.y0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0425y0 extends e60.T {
    public static final int m = 2;
    public final U50.C0388f0 c;
    public java.util.List<org.eclipse.jgit.transport.C1320c0> d;
    public e60.N<org.eclipse.jgit.transport.C1320c0> e;
    public boolean f;
    public boolean g = true;
    public int h = 9;
    public java.io.File i;
    public U50.C0425y0.a j;
    public java.util.zip.Inflater k;
    public p60.C1432a l;

    public C0425y0(U50.C0388f0 c0388f0) {
        this.c = c0388f0;
        this.l = new p60.C1432a(c0388f0.k());
    }

    private e60.M I0(e60.M m2, long j) {
        org.eclipse.jgit.transport.C1320c0 c1320c0 = new org.eclipse.jgit.transport.C1320c0(m2);
        c1320c0.W0(j);
        c1320c0.V0((int) this.j.b.getValue());
        this.d.add(c1320c0);
        this.e.d(c1320c0);
        return m2;
    }

    public static java.io.File R0(java.io.File file) {
        java.lang.String name = file.getName();
        return new java.io.File(file.getParentFile(), java.lang.String.valueOf(name.substring(0, name.lastIndexOf(46))) + ".idx");
    }

    public static int a1(byte[] bArr, int i) {
        java.lang.System.arraycopy(e60.C0805v.w, 0, bArr, 0, 4);
        v60.I.k(bArr, 4, 2);
        v60.I.k(bArr, 8, i);
        return 12;
    }

    public static void c1(java.io.File file, byte[] bArr, java.util.List<org.eclipse.jgit.transport.C1320c0> list) throws java.io.IOException {
        try {
            java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(file);
            try {
                U50.AbstractC0417u0.b(fileOutputStream, 2).d(list, bArr);
            } finally {
                fileOutputStream.close();
            }
        } finally {
        }
    }

    private long o0(int i, long j) throws java.io.IOException {
        if (this.j == null) {
            p0();
        }
        long jF = this.j.f();
        this.j.c(i, j);
        return jF;
    }

    private void p0() throws java.io.IOException {
        this.d = new v60.C1741b();
        this.e = new e60.N<>();
        this.f = true;
        this.i = java.io.File.createTempFile("insert_", ".pack", this.c.l());
        U50.C0425y0.a aVar = new U50.C0425y0.a(this.i);
        this.j = aVar;
        byte[] bArr = aVar.a;
        aVar.write(bArr, 0, a1(bArr, 1));
    }

    private void w0() {
        this.d = null;
        this.e = null;
        this.i = null;
        this.j = null;
    }

    public final e60.M F0(java.util.List<org.eclipse.jgit.transport.C1320c0> list) {
        x60.a aVarK = b().k();
        byte[] bArrA = a();
        java.util.Iterator<org.eclipse.jgit.transport.C1320c0> it = list.iterator();
        while (it.hasNext()) {
            it.next().n(bArrA, 0);
            aVarK.t(bArrA, 0, 20);
        }
        return e60.M.v0(aVarK.d());
    }

    public int M0() {
        return a().length;
    }

    public final java.util.zip.Inflater U0() {
        java.util.zip.Inflater inflater = this.k;
        if (inflater == null) {
            this.k = e60.H.a();
        } else {
            inflater.reset();
        }
        return this.k;
    }

    public void W0(int i) {
        this.h = i;
    }

    @Override // e60.T, java.lang.AutoCloseable
    public void close() {
        java.io.File file;
        try {
            U50.C0425y0.a aVar = this.j;
            if (aVar != null) {
                try {
                    aVar.close();
                } catch (java.io.IOException unused) {
                }
            }
            if (this.f && (file = this.i) != null) {
                try {
                    v60.C1758t.g(file);
                } catch (java.io.IOException unused2) {
                }
                try {
                    v60.C1758t.g(R0(this.i));
                } catch (java.io.IOException unused3) {
                }
                this.f = false;
            }
            w0();
            try {
                e60.H.c(this.k);
            } finally {
            }
        } catch (java.lang.Throwable th) {
            w0();
            try {
                e60.H.c(this.k);
                throw th;
            } finally {
            }
        }
    }

    @Override // e60.T
    public void flush() throws java.io.IOException {
        boolean z = true;
        if (this.i == null) {
            return;
        }
        U50.C0425y0.a aVar = this.j;
        if (aVar == null) {
            throw new java.io.IOException();
        }
        try {
            byte[] bArrE = aVar.e();
            this.j = null;
            java.util.Collections.sort(this.d);
            java.io.File fileR0 = R0(this.i);
            c1(fileR0, bArrE, this.d);
            java.io.File file = new java.io.File(this.c.D(), "pack-" + F0(this.d).Q() + ".pack");
            this.c.y(file);
            this.i.setReadOnly();
            java.io.File file2 = this.i;
            java.nio.file.StandardCopyOption standardCopyOption = java.nio.file.StandardCopyOption.ATOMIC_MOVE;
            v60.C1758t.I(file2, file, standardCopyOption);
            java.io.File fileR02 = R0(file);
            fileR0.setReadOnly();
            try {
                v60.C1758t.I(fileR0, fileR02, standardCopyOption);
                try {
                    U50.G gN = U50.G.n(file);
                    if (this.l.a(gN.r())) {
                        gN.s();
                    }
                    z = false;
                } catch (java.lang.InterruptedException unused) {
                }
                try {
                    this.c.u(file);
                    this.f = false;
                } finally {
                    w0();
                    if (z) {
                        java.lang.Thread.currentThread().interrupt();
                    }
                }
            } catch (java.io.IOException e) {
                e = e;
                java.io.File file3 = new java.io.File(fileR02.getParentFile(), java.lang.String.valueOf(fileR02.getName()) + ".new");
                try {
                    v60.C1758t.I(fileR0, file3, java.nio.file.StandardCopyOption.ATOMIC_MOVE);
                    fileR0 = file3;
                } catch (java.io.IOException e2) {
                    e = e2;
                }
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().U8, fileR0, fileR02), e);
            }
        } catch (java.lang.Throwable th) {
            this.j = null;
            throw th;
        }
    }

    @Override // e60.T
    public e60.M g(int i, long j, java.io.InputStream inputStream) throws java.io.IOException {
        byte[] bArrA = a();
        if (j <= bArrA.length) {
            int i2 = (int) j;
            v60.A.c(inputStream, bArrA, 0, i2);
            return o(i, bArrA, 0, i2);
        }
        long jO0 = o0(i, j);
        x60.a aVarB = b();
        aVarB.s(e60.C0805v.e(i));
        aVarB.r((byte) 32);
        aVarB.s(e60.C0805v.c(j));
        aVarB.r((byte) 0);
        while (0 < j) {
            int i3 = inputStream.read(bArrA, 0, (int) java.lang.Math.min(bArrA.length, j));
            if (i3 <= 0) {
                throw new java.io.EOFException();
            }
            aVarB.t(bArrA, 0, i3);
            this.j.c.write(bArrA, 0, i3);
            j -= i3;
        }
        this.j.c.finish();
        return I0(aVarB.q(), jO0);
    }

    @Override // e60.T
    public e60.M o(int i, byte[] bArr, int i2, int i3) throws java.io.IOException {
        e60.M mE = e(i, bArr, i2, i3);
        e60.N<org.eclipse.jgit.transport.C1320c0> n = this.e;
        if (n != null && n.o(mE)) {
            return mE;
        }
        if (this.g && this.c.K(mE)) {
            return mE;
        }
        long jO0 = o0(i, i3);
        this.j.c.write(bArr, i2, i3);
        this.j.c.finish();
        return I0(mE, jO0);
    }

    public void v0(boolean z) {
        this.g = z;
    }

    @Override // e60.T
    public org.eclipse.jgit.transport.AbstractC1314a0 x(java.io.InputStream inputStream) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // e60.T
    public e60.V z() {
        return new U50.C0425y0.b(this, null);
    }

    /* renamed from: U50.y0$a */
    public class a extends java.io.OutputStream {
        public final byte[] a;
        public final java.util.zip.CRC32 b;
        public final java.util.zip.DeflaterOutputStream c;
        public final java.io.RandomAccessFile d;
        public final w60.e e;
        public final java.util.zip.Deflater f;
        public boolean g;

        public a(java.io.File file) throws java.io.IOException {
            java.io.RandomAccessFile randomAccessFile = new java.io.RandomAccessFile(file, "rw");
            this.d = randomAccessFile;
            this.e = new w60.e(new java.io.FileOutputStream(randomAccessFile.getFD()));
            java.util.zip.Deflater deflater = new java.util.zip.Deflater(U50.C0425y0.this.h);
            this.f = deflater;
            this.c = new java.util.zip.DeflaterOutputStream(this, deflater, 8192);
            this.a = new byte[32];
            this.b = new java.util.zip.CRC32();
            this.g = true;
        }

        public void c(int i, long j) throws java.io.IOException {
            this.b.reset();
            this.f.reset();
            write(this.a, 0, d(i, j));
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            this.f.end();
            try {
                this.e.close();
            } finally {
                this.d.close();
            }
        }

        public final int d(int i, long j) {
            long j2 = j >>> 4;
            this.a[0] = (byte) ((i << 4) | (j2 > 0 ? 128 : 0) | (j & 15));
            int i2 = 1;
            while (j2 > 0) {
                long j3 = j2 >>> 7;
                int i3 = i2 + 1;
                this.a[i2] = (byte) ((j2 & 127) | (j3 > 0 ? 128 : 0));
                i2 = i3;
                j2 = j3;
            }
            return i2;
        }

        public byte[] e() throws java.io.IOException {
            try {
                this.d.seek(0L);
                w60.e eVar = this.e;
                byte[] bArr = this.a;
                eVar.write(bArr, 0, U50.C0425y0.a1(bArr, U50.C0425y0.this.d.size()));
                byte[] bArrA = U50.C0425y0.this.a();
                x60.a aVarK = U50.C0425y0.this.b().k();
                this.d.seek(0L);
                while (true) {
                    int i = this.d.read(bArrA);
                    if (i < 0) {
                        byte[] bArrD = aVarK.d();
                        this.e.write(bArrD, 0, bArrD.length);
                        return bArrD;
                    }
                    aVarK.t(bArrA, 0, i);
                }
            } finally {
                close();
            }
        }

        public long f() {
            return this.e.a();
        }

        public byte[] g(long j, int i) throws java.util.zip.DataFormatException, java.io.IOException {
            try {
                byte[] bArr = new byte[i];
                byte[] bArrA = U50.C0425y0.this.a();
                java.util.zip.Inflater inflaterU0 = U50.C0425y0.this.U0();
                long jO = j + o(j, inflaterU0, bArrA);
                int i2 = 0;
                while (true) {
                    int iInflate = inflaterU0.inflate(bArr, i2, i - i2);
                    i2 += iInflate;
                    if (inflaterU0.finished()) {
                        return bArr;
                    }
                    if (inflaterU0.needsInput()) {
                        jO += o(jO, inflaterU0, bArrA);
                    } else if (iInflate == 0) {
                        throw new java.util.zip.DataFormatException();
                    }
                }
            } catch (java.lang.OutOfMemoryError unused) {
                return null;
            }
        }

        public void j(long j) throws java.io.IOException {
            this.d.seek(j);
            this.g = false;
        }

        public final int o(long j, java.util.zip.Inflater inflater, byte[] bArr) throws java.io.IOException {
            if (this.d.getFilePointer() != j) {
                j(j);
            }
            int i = this.d.read(bArr);
            if (i < 0) {
                throw new java.io.EOFException(P50.a.d().Hc);
            }
            inflater.setInput(bArr, 0, i);
            return i;
        }

        @Override // java.io.OutputStream
        public void write(int i) throws java.io.IOException {
            byte[] bArr = this.a;
            bArr[0] = (byte) i;
            write(bArr, 0, 1);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
            this.b.update(bArr, i, i2);
            if (!this.g) {
                java.io.RandomAccessFile randomAccessFile = this.d;
                randomAccessFile.seek(randomAccessFile.length());
                this.g = true;
            }
            this.e.write(bArr, i, i2);
        }
    }

    /* renamed from: U50.y0$b */
    public class b extends e60.V {
        public final e60.V c;

        /* renamed from: U50.y0$b$a */
        public class a extends e60.U {
            public final int a;
            public final long b;
            public final long c;

            public a(int i, long j, long j2) {
                this.a = i;
                this.b = j;
                this.c = j2;
            }

            @Override // e60.U
            public byte[] e() throws H50.C0257s {
                throw new H50.C0257s.b(U50.C0425y0.b.this.z(), this.b);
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
            public e60.W j() throws java.io.IOException {
                int length = U50.C0425y0.this.a().length;
                U50.C0425y0.this.j.j(this.c);
                return new e60.W.a(this.a, this.b, new java.io.BufferedInputStream(new java.util.zip.InflaterInputStream(new U50.C0425y0.b.a.C0071a(java.nio.channels.Channels.newInputStream(U50.C0425y0.this.j.d.getChannel())), U50.C0425y0.this.U0(), length), length));
            }

            /* renamed from: U50.y0$b$a$a, reason: collision with other inner class name */
            public class C0071a extends java.io.FilterInputStream {
                public C0071a(java.io.InputStream inputStream) {
                    super(inputStream);
                }

                @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                }

                @Override // java.io.FilterInputStream, java.io.InputStream
                public int read() throws java.io.IOException {
                    U50.C0425y0.this.j.g = false;
                    return super.read();
                }

                @Override // java.io.FilterInputStream, java.io.InputStream
                public int read(byte[] bArr) throws java.io.IOException {
                    U50.C0425y0.this.j.g = false;
                    return super.read(bArr);
                }

                @Override // java.io.FilterInputStream, java.io.InputStream
                public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
                    U50.C0425y0.this.j.g = false;
                    return super.read(bArr, i, i2);
                }
            }
        }

        public b() {
            e60.V vG = U50.C0425y0.this.c.g();
            this.c = vG;
            l0(vG.z());
        }

        private byte[] o0(org.eclipse.jgit.transport.C1320c0 c1320c0, long j, int i) throws java.io.IOException {
            try {
                return U50.C0425y0.this.j.g(j, i);
            } catch (java.util.zip.DataFormatException e) {
                throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().k8, java.lang.Long.valueOf(c1320c0.S0()), U50.C0425y0.this.i.getAbsolutePath()), e);
            }
        }

        @Override // e60.V
        public e60.V Q() {
            return U50.C0425y0.this.c.g();
        }

        @Override // e60.V
        public e60.U X(e60.AbstractC0782b abstractC0782b, int i) throws java.io.IOException {
            org.eclipse.jgit.transport.C1320c0 c1320c0;
            byte[] bArrO0;
            if (U50.C0425y0.this.e != null && (c1320c0 = (org.eclipse.jgit.transport.C1320c0) U50.C0425y0.this.e.i(abstractC0782b)) != null) {
                byte[] bArrA = U50.C0425y0.this.a();
                U50.C0425y0.this.j.j(c1320c0.S0());
                int i2 = U50.C0425y0.this.j.d.read(bArrA, 0, 20);
                if (i2 <= 0) {
                    throw new java.io.EOFException(P50.a.d().Hc);
                }
                byte b = bArrA[0];
                int i3 = b & v60.C1740a.b;
                int i4 = (i3 >> 4) & 7;
                if (i4 == 6 || i4 == 7) {
                    throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().N0, java.lang.Integer.toString(i4)));
                }
                if (i != -1 && i4 != i) {
                    throw new H50.C0253n(abstractC0782b.e(), i);
                }
                int i5 = 4;
                int i6 = 1;
                int i7 = i3;
                long j = b & 15;
                while ((i7 & 128) != 0) {
                    if (i6 >= i2) {
                        throw new java.io.EOFException(P50.a.d().Hc);
                    }
                    int i8 = i6 + 1;
                    int i9 = bArrA[i6] & v60.C1740a.b;
                    j += (r0 & 127) << i5;
                    i5 += 7;
                    i6 = i8;
                    i7 = i9;
                }
                long jS0 = c1320c0.S0() + i6;
                return (j >= ((long) z()) || (bArrO0 = o0(c1320c0, jS0, (int) j)) == null) ? new U50.C0425y0.b.a(i4, j, jS0) : new e60.U.b(i4, bArrO0);
            }
            return this.c.X(abstractC0782b, i);
        }

        @Override // e60.V
        public java.util.Collection<e60.M> a0(e60.C0780a c0780a) throws java.io.IOException {
            java.util.Collection<e60.M> collectionA0 = this.c.a0(c0780a);
            if (U50.C0425y0.this.d == null) {
                return collectionA0;
            }
            java.util.HashSet hashSet = new java.util.HashSet(collectionA0.size() + 2);
            hashSet.addAll(collectionA0);
            for (org.eclipse.jgit.transport.C1320c0 c1320c0 : U50.C0425y0.this.d) {
                if (c0780a.m(c1320c0) == 0) {
                    hashSet.add(c1320c0.e());
                }
            }
            return hashSet;
        }

        @Override // e60.V, java.lang.AutoCloseable
        public void close() {
            this.c.close();
        }

        @Override // e60.V
        public e60.T r() {
            return U50.C0425y0.this;
        }

        @Override // e60.V
        public java.util.Set<e60.M> x() throws java.io.IOException {
            return this.c.x();
        }

        public /* synthetic */ b(U50.C0425y0 c0425y0, U50.C0425y0.b bVar) {
            this();
        }
    }
}
