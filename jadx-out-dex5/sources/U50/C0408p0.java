package U50;

/* renamed from: U50.p0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0408p0 implements java.lang.Iterable<U50.AbstractC0411r0.b> {
    public static final R60.c v = R60.e.l(U50.C0408p0.class);
    public static final java.util.Comparator<U50.C0408p0> w = new java.util.Comparator() { // from class: U50.o0
        @Override // java.util.Comparator
        public final int compare(java.lang.Object obj, java.lang.Object obj2) {
            return U50.C0408p0.R((U50.C0408p0) obj, (U50.C0408p0) obj2);
        }
    };
    public static final /* synthetic */ boolean x = false;
    public final java.io.File a;
    public final int b;
    public java.io.File c;
    public volatile java.lang.String d;
    public final int e;
    public java.io.RandomAccessFile f;
    public long h;
    public int i;
    public int j;
    public java.time.Instant k;
    public U50.C0410q0 l;
    public volatile boolean m;
    public volatile java.lang.Exception n;
    public boolean o;
    public byte[] q;
    public volatile U50.AbstractC0411r0 r;
    public U50.A0 s;
    public U50.AbstractC0394i0 t;
    public volatile v60.E u;
    public final java.lang.Object g = new java.lang.Object();
    public java.util.concurrent.atomic.AtomicInteger p = new java.util.concurrent.atomic.AtomicInteger();

    /* renamed from: U50.p0$a */
    public static class a {
        public final U50.C0408p0.a a;
        public final long b;
        public final int c;
        public final int d;
        public final long e;

        public a(U50.C0408p0.a aVar, long j, int i, int i2, long j2) {
            this.a = aVar;
            this.b = j;
            this.c = i;
            this.d = i2;
            this.e = j2;
        }
    }

    public C0408p0(java.io.File file, int i) {
        this.a = file;
        U50.C0410q0 c0410q0Z = U50.C0410q0.z(file);
        this.l = c0410q0Z;
        this.k = c0410q0Z.k();
        this.b = i;
        this.e = java.lang.System.identityHashCode(this) * 31;
        this.h = Long.MAX_VALUE;
    }

    public static /* synthetic */ int R(U50.C0408p0 c0408p0, U50.C0408p0 c0408p02) {
        return c0408p02.k.compareTo(c0408p0.k);
    }

    public U50.C0410q0 A() {
        return this.l;
    }

    public U50.AbstractC0411r0 B() throws java.io.IOException {
        return M();
    }

    public long C() throws java.io.IOException {
        return M().h();
    }

    public long D(U50.X0 x0, long j) throws java.io.IOException {
        long j2;
        byte[] bArr = x0.c;
        Y(j, bArr, 0, 20, x0);
        byte b = bArr[0];
        int i = b & v60.C1740a.b;
        int i2 = (i >> 4) & 7;
        long j3 = b & 15;
        int i3 = 4;
        int i4 = 1;
        while ((i & 128) != 0) {
            int i5 = i4 + 1;
            int i6 = bArr[i4] & v60.C1740a.b;
            j3 += (r9 & 127) << i3;
            i3 += 7;
            i4 = i5;
            i = i6;
        }
        if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) {
            return j3;
        }
        if (i2 == 6) {
            int i7 = i4 + 1;
            int i8 = bArr[i4] & v60.C1740a.b;
            while ((i8 & 128) != 0) {
                i8 = bArr[i7] & v60.C1740a.b;
                i7++;
            }
            j2 = j + i7;
        } else {
            if (i2 != 7) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Uc, java.lang.Integer.valueOf(i2)));
            }
            j2 = j + i4 + 20;
        }
        try {
            return W50.b.f(z(x0, j2));
        } catch (java.util.zip.DataFormatException e) {
            throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().k8, java.lang.Long.valueOf(j), H()), e);
        }
    }

    public long E(U50.X0 x0, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        long jD = M().d(abstractC0782b);
        if (0 < jD) {
            return D(x0, jD);
        }
        return -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x008c, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int F(U50.X0 x0, long j) throws java.io.IOException {
        byte[] bArr = x0.c;
        while (true) {
            Y(j, bArr, 0, 20, x0);
            int i = bArr[0] & v60.C1740a.b;
            int i2 = (i >> 4) & 7;
            int i3 = 1;
            if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) {
                break;
            }
            if (i2 == 6) {
                while ((i & 128) != 0) {
                    int i4 = bArr[i3] & v60.C1740a.b;
                    i3++;
                    i = i4;
                }
                int i5 = i3 + 1;
                byte b = bArr[i3];
                int i6 = b & v60.C1740a.b;
                long j2 = b & 127;
                while ((i6 & 128) != 0) {
                    int i7 = i5 + 1;
                    i6 = bArr[i5] & v60.C1740a.b;
                    j2 = ((j2 + 1) << 7) + (r0 & 127);
                    i5 = i7;
                }
                j -= j2;
            } else {
                if (i2 != 7) {
                    throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Uc, java.lang.Integer.valueOf(i2)));
                }
                while ((i & 128) != 0) {
                    int i8 = bArr[i3] & v60.C1740a.b;
                    i3++;
                    i = i8;
                }
                Y(j + i3, bArr, 0, 20, x0);
                j = t(e60.M.v0(bArr));
            }
        }
    }

    public e60.AbstractC0782b G() {
        return e60.M.v0(this.q);
    }

    public java.io.File H() {
        return this.a;
    }

    public java.lang.String I() {
        java.lang.String name = this.d;
        if (name == null) {
            name = H().getName();
            if (name.startsWith("pack-")) {
                name = name.substring(5);
            }
            if (name.endsWith(".pack")) {
                name = name.substring(0, name.length() - 5);
            }
            this.d = name;
        }
        return name;
    }

    public final synchronized U50.A0 J() throws java.io.IOException {
        try {
            if (this.s == null) {
                this.s = new U50.A0(M());
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.s;
    }

    public final boolean K(W50.q qVar) {
        return (qVar.a() & this.b) != 0;
    }

    public boolean L(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        long jD = M().d(abstractC0782b);
        return 0 < jD && !P(jD);
    }

    public final U50.AbstractC0411r0 M() throws java.io.IOException {
        U50.AbstractC0411r0 abstractC0411r0 = this.r;
        if (abstractC0411r0 == null) {
            synchronized (this) {
                try {
                    abstractC0411r0 = this.r;
                    if (abstractC0411r0 == null) {
                        if (this.m) {
                            throw new H50.D(this.a, this.n);
                        }
                        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
                        W50.q qVar = W50.q.e;
                        U50.AbstractC0411r0 abstractC0411r0R = U50.AbstractC0411r0.r(r(qVar));
                        R60.c cVar = v;
                        if (cVar.f()) {
                            cVar.h(java.lang.String.format("Opening pack index %s, size %.3f MB took %d ms", r(qVar).getAbsolutePath(), java.lang.Float.valueOf(r(qVar).length() / 1048576.0f), java.lang.Long.valueOf(java.lang.System.currentTimeMillis() - jCurrentTimeMillis)));
                        }
                        byte[] bArr = this.q;
                        if (bArr == null) {
                            byte[] bArr2 = abstractC0411r0R.a;
                            this.q = bArr2;
                            this.l.A(e60.M.v0(bArr2));
                        } else if (!java.util.Arrays.equals(bArr, abstractC0411r0R.a)) {
                            throw new H50.E(java.text.MessageFormat.format(P50.a.d().A8, this.a.getPath(), e60.M.v0(this.q).Q(), e60.M.v0(abstractC0411r0R.a).Q()));
                        }
                        this.r = abstractC0411r0R;
                        abstractC0411r0 = abstractC0411r0R;
                    }
                } catch (java.io.InterruptedIOException e) {
                    throw e;
                } catch (java.io.IOException e2) {
                    this.m = true;
                    this.n = e2;
                    throw e2;
                } finally {
                }
            }
        }
        return abstractC0411r0;
    }

    public int N() {
        return this.p.incrementAndGet();
    }

    public boolean O() {
        return this.m;
    }

    public final boolean P(long j) {
        boolean zC;
        v60.E e = this.u;
        if (e == null) {
            return false;
        }
        synchronized (e) {
            zC = e.c(j);
        }
        return zC;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
    
        r12 = r3;
        r15 = 0;
        r7 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ef, code lost:
    
        r6 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f0, code lost:
    
        if (r12 != null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f9, code lost:
    
        if (r6 >= r26.z()) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00fb, code lost:
    
        r9 = l(r19 + r11, (int) r6, r26);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0103, code lost:
    
        if (r12 == null) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0105, code lost:
    
        r7 = r3;
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0176, code lost:
    
        if (r9 == null) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x017d, code lost:
    
        return new e60.U.b(r3, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x018d, code lost:
    
        return new U50.Y(r3, r6, r19, r11, r25, r26.h);
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010a A[LOOP:2: B:48:0x010a->B:67:0x014d, LOOP_START, PHI: r9 r12 r15
  0x010a: PHI (r9v5 byte[]) = (r9v4 byte[]), (r9v6 byte[]) binds: [B:47:0x0108, B:67:0x014d] A[DONT_GENERATE, DONT_INLINE]
  0x010a: PHI (r12v4 U50.p0$a) = (r12v3 U50.p0$a), (r12v5 U50.p0$a) binds: [B:47:0x0108, B:67:0x014d] A[DONT_GENERATE, DONT_INLINE]
  0x010a: PHI (r15v4 int) = (r15v3 int), (r15v5 int) binds: [B:47:0x0108, B:67:0x014d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016a A[Catch: DataFormatException -> 0x0087, TRY_ENTER, TryCatch #0 {DataFormatException -> 0x0087, blocks: (B:6:0x0014, B:7:0x0029, B:18:0x003e, B:53:0x0120, B:50:0x010f, B:52:0x0113, B:75:0x016a, B:76:0x0175, B:21:0x0073, B:23:0x007d, B:28:0x008f, B:29:0x00a6, B:30:0x00a7, B:31:0x00b5, B:33:0x00b9, B:36:0x00ce, B:38:0x00d8, B:39:0x00dd, B:42:0x00f2, B:78:0x0178, B:80:0x017e, B:44:0x00fb, B:82:0x018e), top: B:88:0x0014 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e60.U S(U50.X0 x0, long j) throws H50.C0257s, java.io.IOException {
        long j2;
        int i;
        int i2;
        int i3;
        long jT;
        U50.C0408p0.a aVar;
        int i4;
        try {
            byte[] bArr = x0.c;
            byte[] bArrL = null;
            j2 = j;
            U50.C0408p0.a aVar2 = null;
            while (true) {
                try {
                    Y(j2, bArr, 0, 20, x0);
                    byte b = bArr[0];
                    int i5 = b & v60.C1740a.b;
                    int i6 = 7;
                    int i7 = (i5 >> 4) & 7;
                    int i8 = 1;
                    long j3 = b & 15;
                    int i9 = 1;
                    int i10 = 4;
                    while ((i5 & 128) != 0) {
                        long j4 = j3;
                        int i11 = i8;
                        int i12 = i9 + 1;
                        int i13 = bArr[i9] & v60.C1740a.b;
                        j3 = ((r4 & 127) << i10) + j4;
                        i6 = 7;
                        i10 += 7;
                        i8 = i11;
                        i9 = i12;
                        i5 = i13;
                    }
                    if (i7 == i8 || i7 == 2 || i7 == 3 || i7 == 4) {
                        break;
                    }
                    if (i7 == 6) {
                        long j5 = j3;
                        i3 = i8;
                        byte b2 = bArr[i9];
                        int i14 = b2 & v60.C1740a.b;
                        long j6 = b2 & 127;
                        int i15 = i9 + 1;
                        while ((i14 & 128) != 0) {
                            i14 = bArr[i15] & v60.C1740a.b;
                            j6 = ((j6 + 1) << i6) + (r2 & 127);
                            i15++;
                            i6 = 7;
                        }
                        jT = j2 - j6;
                        aVar = new U50.C0408p0.a(aVar2, j2, (int) j5, i15, jT);
                        if (j5 != aVar.c) {
                            break;
                        }
                        U50.C0393i.a aVarB = x0.p0().b(this, jT);
                        if (aVarB != null) {
                            i4 = aVarB.b;
                            bArrL = aVarB.a;
                            break;
                        }
                        j2 = jT;
                        aVar2 = aVar;
                    } else {
                        if (i7 != i6) {
                            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Uc, java.lang.Integer.valueOf(i7)));
                        }
                        Y(j2 + i9, bArr, 0, 20, x0);
                        jT = t(e60.M.v0(bArr));
                        long j7 = j3;
                        i3 = i8;
                        aVar = new U50.C0408p0.a(aVar2, j2, (int) j3, i9 + 20, jT);
                        if (j7 != aVar.c) {
                            break;
                        }
                        U50.C0393i.a aVarB2 = x0.p0().b(this, jT);
                        if (aVarB2 != null) {
                            i4 = aVarB2.b;
                            bArrL = aVarB2.a;
                            break;
                        }
                        j2 = jT;
                        aVar2 = aVar;
                    }
                    if (bArrL != null) {
                        throw new java.io.IOException(P50.a.d().r5);
                    }
                    while (true) {
                        if (i2 != 0) {
                            i2 = 0;
                        } else if (aVar2.a == null) {
                            x0.p0().g(this, aVar2.e, bArrL, i);
                        }
                        long j8 = aVar2.b;
                        try {
                            byte[] bArrL2 = l(aVar2.d + j8, aVar2.c, x0);
                            if (bArrL2 == null) {
                                throw new H50.C0257s.c(new java.lang.OutOfMemoryError());
                            }
                            long jF = W50.b.f(bArrL2);
                            if (2147483647L <= jF) {
                                throw new H50.C0257s.a();
                            }
                            try {
                                byte[] bArr2 = new byte[(int) jF];
                                W50.b.b(bArrL, bArrL2, bArr2);
                                aVar2 = aVar2.a;
                                if (aVar2 == null) {
                                    return new e60.U.b(i, bArr2);
                                }
                                bArrL = bArr2;
                            } catch (java.lang.OutOfMemoryError e) {
                                throw new H50.C0257s.c(e);
                            }
                        } catch (java.util.zip.DataFormatException e2) {
                            e = e2;
                            j2 = j8;
                            throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().k8, java.lang.Long.valueOf(j2), H()), e);
                        }
                    }
                } catch (java.util.zip.DataFormatException e3) {
                    e = e3;
                }
            }
            i = i4;
            aVar2 = aVar;
            i2 = i3;
            if (bArrL != null) {
            }
        } catch (java.util.zip.DataFormatException e4) {
            e = e4;
            j2 = j;
        }
    }

    public U50.AbstractC0387f T(long j, int i) throws java.io.IOException {
        java.nio.MappedByteBuffer map;
        synchronized (this.g) {
            long j2 = this.h;
            if (j2 < i + j) {
                i = (int) (j2 - j);
            }
            try {
                map = this.f.getChannel().map(java.nio.channels.FileChannel.MapMode.READ_ONLY, j, i);
            } catch (java.io.IOException unused) {
                java.lang.System.gc();
                java.lang.System.runFinalization();
                map = this.f.getChannel().map(java.nio.channels.FileChannel.MapMode.READ_ONLY, j, i);
            }
            if (map.hasArray()) {
                return new U50.C0383d(this, j, map.array());
            }
            return new U50.C0385e(this, j, map);
        }
    }

    public final void U() throws java.io.IOException {
        U50.AbstractC0411r0 abstractC0411r0M = M();
        byte[] bArr = new byte[20];
        this.f.seek(0L);
        this.f.readFully(bArr, 0, 12);
        if (v60.O.v(bArr, 0, e60.C0805v.w) != 4) {
            throw new H50.C0263y(P50.a.d().a8);
        }
        long jG = v60.I.g(bArr, 4);
        long jG2 = v60.I.g(bArr, 8);
        if (jG != 2 && jG != 3) {
            throw new H50.Y(jG);
        }
        if (jG2 != abstractC0411r0M.h()) {
            throw new H50.E(java.text.MessageFormat.format(P50.a.d().O8, java.lang.Long.valueOf(jG2), java.lang.Long.valueOf(abstractC0411r0M.h()), H()));
        }
        this.f.seek(this.h - 20);
        this.f.readFully(bArr, 0, 20);
        if (!java.util.Arrays.equals(bArr, this.q)) {
            throw new H50.E(java.text.MessageFormat.format(P50.a.d().A8, H(), e60.M.v0(bArr).Q(), e60.M.v0(abstractC0411r0M.a).Q()));
        }
    }

    public final void V(boolean z, java.lang.Exception exc) {
        this.i = 0;
        this.j = 0;
        this.m = z;
        this.n = exc;
        m();
    }

    public U50.C0383d W(long j, int i) throws java.io.IOException {
        java.io.RandomAccessFile randomAccessFile;
        U50.C0383d c0383d;
        synchronized (this.g) {
            try {
                if (this.m || (randomAccessFile = this.f) == null) {
                    throw new H50.D(this.a, this.n);
                }
                long j2 = this.h;
                if (j2 < i + j) {
                    i = (int) (j2 - j);
                }
                byte[] bArr = new byte[i];
                randomAccessFile.seek(j);
                this.f.readFully(bArr, 0, i);
                c0383d = new U50.C0383d(this, j, bArr);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return c0383d;
    }

    public final void Y(long j, byte[] bArr, int i, int i2, U50.X0 x0) throws java.io.IOException {
        if (x0.m0(this, j, bArr, i, i2) != i2) {
            throw new java.io.EOFException();
        }
    }

    public U50.C0380b0 Z(U50.X0 x0, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        long jD = M().d(abstractC0782b);
        if (jD < 0) {
            return null;
        }
        byte[] bArr = x0.c;
        Y(jD, bArr, 0, 20, x0);
        int i = bArr[0] & v60.C1740a.b;
        int i2 = (i >> 4) & 7;
        int i3 = 1;
        while ((i & 128) != 0) {
            int i4 = i3 + 1;
            int i5 = bArr[i3] & v60.C1740a.b;
            i3 = i4;
            i = i5;
        }
        long jU = u(jD) - jD;
        if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) {
            return U50.C0380b0.g(this, jD, jU - i3);
        }
        if (i2 != 6) {
            if (i2 != 7) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Uc, java.lang.Integer.valueOf(i2)));
            }
            long j = i3;
            Y(jD + j, bArr, 0, 20, x0);
            return U50.C0380b0.f(this, jD, (jU - j) - 20, e60.M.v0(bArr));
        }
        int i6 = i3 + 1;
        byte b = bArr[i3];
        int i7 = b & v60.C1740a.b;
        long j2 = b & 127;
        while ((i7 & 128) != 0) {
            int i8 = i6 + 1;
            i7 = bArr[i6] & v60.C1740a.b;
            j2 = ((j2 + 1) << 7) + (r14 & 127);
            i6 = i8;
        }
        return U50.C0380b0.e(this, jD, jU - i6, jD - j2);
    }

    public void a0() {
        this.p.set(0);
    }

    public void b0(java.util.Set<e60.M> set, e60.C0780a c0780a, int i) throws java.io.IOException {
        M().u(set, c0780a, i);
    }

    public final void c0(long j) {
        v60.E e = this.u;
        if (e == null) {
            synchronized (this.g) {
                try {
                    e = this.u;
                    if (e == null) {
                        e = new v60.E();
                        this.u = e;
                    }
                } finally {
                }
            }
        }
        synchronized (e) {
            e.a(j);
        }
    }

    public void close() {
        U50.R0.x(this);
        synchronized (this) {
            this.r = null;
            this.s = null;
        }
    }

    public final synchronized void d(W50.p pVar) throws H50.L {
        int i = this.j + 1;
        this.j = i;
        if (i == 1 && this.i == 0) {
            try {
                n();
            } catch (java.io.IOException e) {
                throw new H50.L(pVar, e);
            }
        }
    }

    public void d0() {
        this.m = true;
    }

    public boolean e0() {
        if (this.c == null) {
            this.c = r(W50.q.f);
        }
        return this.c.exists();
    }

    public synchronized boolean g() throws java.io.IOException {
        int i = this.i + 1;
        this.i = i;
        if (i != 1) {
            return false;
        }
        if (this.j == 0) {
            n();
        }
        return true;
    }

    public final void h(W50.r rVar, U50.C0382c0 c0382c0, boolean z, U50.X0 x0) throws java.io.IOException, H50.L {
        d(c0382c0);
        try {
            i(rVar, c0382c0, z, x0);
        } finally {
            p();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0217  */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v22, types: [U50.c0] */
    /* JADX WARN: Type inference failed for: r8v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(W50.r rVar, U50.C0382c0 c0382c0, boolean z, U50.X0 x0) throws java.lang.UnsupportedOperationException, java.io.IOException, H50.L {
        U50.C0382c0 c0382c02;
        U50.C0382c0 c0382c03;
        long jC;
        long j;
        long j2;
        U50.C0382c0 c0382c04;
        java.util.zip.CRC32 crc32;
        long j3;
        ?? r8;
        long j4;
        int i;
        U50.C0408p0 c0408p0 = this;
        U50.C0382c0 c0382c05 = c0382c0;
        java.util.zip.CRC32 crc322 = z ? new java.util.zip.CRC32() : null;
        java.util.zip.CRC32 crc323 = z ? new java.util.zip.CRC32() : null;
        byte[] bArrB = rVar.b();
        Y(c0382c05.F, bArrB, 0, 20, x0);
        int i2 = 0;
        byte b = bArrB[0];
        int i3 = b & v60.C1740a.b;
        int i4 = (i3 >> 4) & 7;
        long j5 = b & 15;
        int i5 = 4;
        int i6 = 1;
        long j6 = j5;
        while ((i3 & 128) != 0) {
            U50.C0382c0 c0382c06 = c0382c05;
            java.util.zip.CRC32 crc324 = crc323;
            int i7 = i6 + 1;
            int i8 = bArrB[i6] & v60.C1740a.b;
            j6 += (r7 & 127) << i5;
            i5 += 7;
            i6 = i7;
            i2 = 0;
            c0382c05 = c0382c06;
            c0408p0 = this;
            crc323 = crc324;
            i3 = i8;
        }
        if (i4 == 6) {
            while (true) {
                i = i6 + 1;
                if ((bArrB[i6] & org.apache.commons.compress.archivers.zip.X.y) == 0) {
                    break;
                } else {
                    i6 = i;
                }
            }
            if (z) {
                crc322.update(bArrB, i2, i);
                crc323.update(bArrB, i2, i);
            }
            i6 = i;
        } else if (i4 == 7) {
            if (z) {
                crc322.update(bArrB, i2, i6);
                crc323.update(bArrB, i2, i6);
            }
            int i9 = i6;
            Y(c0382c05.F + i6, bArrB, 0, 20, x0);
            if (z) {
                crc322.update(bArrB, i2, 20);
                crc323.update(bArrB, i2, 20);
            }
            i6 = i9 + 20;
        } else if (z) {
            crc322.update(bArrB, i2, i6);
            crc323.update(bArrB, i2, i6);
        }
        long j7 = c0382c05.F + i6;
        long j8 = c0382c05.G;
        long j9 = j6;
        long j10 = j7;
        try {
            U50.C0383d c0383dR0 = x0.R0(this, j7, j8);
            if (z) {
                try {
                    if (M().n()) {
                        jC = M().c(c0382c05);
                        if (c0383dR0 != null) {
                            j = j8;
                            c0383dR0.i(crc322, j10, (int) j);
                        } else {
                            j = j8;
                            long j11 = j;
                            long j12 = j10;
                            while (j11 > 0) {
                                int iMin = (int) java.lang.Math.min(j11, bArrB.length);
                                Y(j12, bArrB, 0, iMin, x0);
                                crc322.update(bArrB, 0, iMin);
                                long j13 = iMin;
                                j12 += j13;
                                j11 -= j13;
                                j = j;
                                c0408p0 = this;
                                c0382c05 = c0382c0;
                            }
                        }
                        if (crc322.getValue() != jC) {
                            c0408p0.c0(c0382c05.F);
                            throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().k8, java.lang.Long.valueOf(c0382c05.F), H()));
                        }
                        j2 = j;
                        c0382c04 = c0382c05;
                        crc32 = crc323;
                        j3 = j10;
                    }
                    if (c0383dR0 == null) {
                        rVar.o(c0382c04, j9);
                        c0383dR0.g(rVar, j3, (int) j2);
                        return;
                    }
                    long j14 = j3;
                    long j15 = j2;
                    if (j15 <= bArrB.length) {
                        if (!z) {
                            long j16 = j14;
                            long j17 = j15;
                            while (j17 > 0) {
                                int iMin2 = (int) java.lang.Math.min(j17, bArrB.length);
                                Y(j16, bArrB, 0, iMin2, x0);
                                long j18 = iMin2;
                                j16 += j18;
                                j17 -= j18;
                            }
                        }
                        rVar.o(c0382c04, j9);
                        rVar.write(bArrB, 0, (int) j15);
                        return;
                    }
                    rVar.o(c0382c04, j9);
                    long j19 = j14;
                    while (j15 > 0) {
                        int iMin3 = (int) java.lang.Math.min(j15, bArrB.length);
                        Y(j19, bArrB, 0, iMin3, x0);
                        java.util.zip.CRC32 crc325 = crc32;
                        if (z) {
                            crc325.update(bArrB, 0, iMin3);
                        }
                        rVar.write(bArrB, 0, iMin3);
                        long j20 = iMin3;
                        j19 += j20;
                        j15 -= j20;
                        crc32 = crc325;
                    }
                    if (z && crc32.getValue() != jC) {
                        throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().k8, java.lang.Long.valueOf(c0382c04.F), H()));
                    }
                    return;
                } catch (java.io.IOException e) {
                    e = e;
                    c0382c03 = c0382c0;
                    throw new H50.L(c0382c03, e);
                } catch (java.util.zip.DataFormatException e2) {
                    e = e2;
                    c0382c02 = c0382c0;
                    c0(c0382c02.F);
                    throw new H50.L(c0382c02, new H50.C0247h(java.text.MessageFormat.format(P50.a.d().k8, java.lang.Long.valueOf(c0382c02.F), H()), e));
                }
            }
            long j21 = j8;
            if (z) {
                java.util.zip.Inflater inflaterW0 = x0.w0();
                byte[] bArr = new byte[1024];
                try {
                    try {
                        if (c0383dR0 != null) {
                            c0383dR0.h(inflaterW0, bArr, j10, (int) j21);
                            j4 = j21;
                        } else {
                            long j22 = j21;
                            long j23 = j10;
                            r8 = j21;
                            while (true) {
                                j4 = r8;
                                if (j22 > 0) {
                                    try {
                                        long j24 = r8;
                                        java.util.zip.Inflater inflater = inflaterW0;
                                        int iMin4 = (int) java.lang.Math.min(j22, bArrB.length);
                                        long j25 = j22;
                                        byte[] bArr2 = bArr;
                                        java.util.zip.CRC32 crc326 = crc323;
                                        long j26 = j10;
                                        Y(j23, bArrB, 0, iMin4, x0);
                                        crc322.update(bArrB, 0, iMin4);
                                        inflater.setInput(bArrB, 0, iMin4);
                                        for (int i10 = 0; inflater.inflate(bArr2, i10, 1024) > 0; i10 = 0) {
                                        }
                                        long j27 = iMin4;
                                        j23 += j27;
                                        j22 = j25 - j27;
                                        bArr = bArr2;
                                        inflaterW0 = inflater;
                                        crc323 = crc326;
                                        j10 = j26;
                                        r8 = j24;
                                    } catch (java.io.IOException e3) {
                                        e = e3;
                                        c0382c03 = r8;
                                        throw new H50.L(c0382c03, e);
                                    } catch (java.util.zip.DataFormatException e4) {
                                        e = e4;
                                        c0382c02 = r8;
                                        c0(c0382c02.F);
                                        throw new H50.L(c0382c02, new H50.C0247h(java.text.MessageFormat.format(P50.a.d().k8, java.lang.Long.valueOf(c0382c02.F), H()), e));
                                    }
                                }
                            }
                            if (inflaterW0.finished() || inflaterW0.getBytesRead() != j4) {
                                r8 = c0382c0;
                                c0(r8.F);
                                throw new java.io.EOFException(java.text.MessageFormat.format(P50.a.d().Qa, java.lang.Long.valueOf(r8.F)));
                            }
                            jC = crc322.getValue();
                            j2 = j4;
                            crc32 = crc323;
                            j3 = j10;
                            c0382c04 = c0382c0;
                        }
                        c0(r8.F);
                        throw new java.io.EOFException(java.text.MessageFormat.format(P50.a.d().Qa, java.lang.Long.valueOf(r8.F)));
                    } catch (java.io.IOException e5) {
                        e = e5;
                        c0382c03 = r8;
                        throw new H50.L(c0382c03, e);
                    } catch (java.util.zip.DataFormatException e6) {
                        e = e6;
                        c0382c02 = r8;
                        c0(c0382c02.F);
                        throw new H50.L(c0382c02, new H50.C0247h(java.text.MessageFormat.format(P50.a.d().k8, java.lang.Long.valueOf(c0382c02.F), H()), e));
                    }
                    if (inflaterW0.finished()) {
                    }
                    r8 = c0382c0;
                } catch (java.io.IOException e7) {
                    e = e7;
                    c0382c03 = c0382c0;
                    throw new H50.L(c0382c03, e);
                } catch (java.util.zip.DataFormatException e8) {
                    e = e8;
                    c0382c02 = c0382c0;
                    c0(c0382c02.F);
                    throw new H50.L(c0382c02, new H50.C0247h(java.text.MessageFormat.format(P50.a.d().k8, java.lang.Long.valueOf(c0382c02.F), H()), e));
                }
            } else {
                j2 = j21;
                crc32 = crc323;
                j3 = j10;
                c0382c04 = c0382c0;
                jC = -1;
            }
            if (c0383dR0 == null) {
            }
        } catch (java.io.IOException e9) {
            e = e9;
            c0382c03 = c0382c05;
        } catch (java.util.zip.DataFormatException e10) {
            e = e10;
            c0382c02 = c0382c05;
        }
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<U50.AbstractC0411r0.b> iterator() {
        try {
            return M().iterator();
        } catch (java.io.IOException unused) {
            return java.util.Collections.emptyList().iterator();
        }
    }

    public void k(W50.r rVar, U50.X0 x0) throws java.io.IOException {
        x0.I0(this, 0L);
        x0.o0(this, this.h, rVar);
    }

    public final byte[] l(long j, int i, U50.X0 x0) throws java.util.zip.DataFormatException, java.io.IOException {
        try {
            byte[] bArr = new byte[i];
            if (x0.v0(this, j, bArr, false) == i) {
                return bArr;
            }
            throw new java.io.EOFException(java.text.MessageFormat.format(P50.a.d().Qa, java.lang.Long.valueOf(j)));
        } catch (java.lang.OutOfMemoryError unused) {
            return null;
        }
    }

    public final void m() {
        synchronized (this.g) {
            java.io.RandomAccessFile randomAccessFile = this.f;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (java.io.IOException unused) {
                }
                this.f = null;
            }
        }
    }

    public final void n() throws java.lang.Exception {
        if (this.m) {
            V(true, this.n);
            throw new H50.D(this.a, this.n);
        }
        try {
            synchronized (this.g) {
                java.io.RandomAccessFile randomAccessFile = new java.io.RandomAccessFile(this.a, "r");
                this.f = randomAccessFile;
                this.h = randomAccessFile.length();
                U();
            }
        } catch (H50.E e) {
            e = e;
            V(true, e);
            throw e;
        } catch (H50.V e2) {
            e = e2;
            V(true, e);
            throw e;
        } catch (H50.X e3) {
            e = e3;
            V(true, e);
            throw e;
        } catch (H50.Y e4) {
            e = e4;
            V(true, e);
            throw e;
        } catch (H50.C0247h e5) {
            e = e5;
            V(true, e);
            throw e;
        } catch (H50.C0263y e6) {
            e = e6;
            V(true, e);
            throw e;
        } catch (java.io.EOFException e7) {
            e = e7;
            V(true, e);
            throw e;
        } catch (java.io.FileNotFoundException e8) {
            V(true ^ this.a.exists(), e8);
            throw e8;
        } catch (java.io.InterruptedIOException e9) {
            V(false, e9);
            throw e9;
        } catch (java.io.IOException e10) {
            e = e10;
            V(false, e);
            throw e;
        } catch (java.lang.RuntimeException e11) {
            e = e11;
            V(false, e);
            throw e;
        } catch (java.nio.file.AccessDeniedException e12) {
            e = e12;
            V(true, e);
            throw e;
        } catch (java.nio.file.NoSuchFileException e13) {
            e = e13;
            V(true, e);
            throw e;
        }
    }

    public final synchronized void p() {
        int i = this.j - 1;
        this.j = i;
        if (i == 0 && this.i == 0) {
            m();
        }
    }

    public synchronized boolean q() {
        boolean z;
        z = true;
        int i = this.i - 1;
        this.i = i;
        if (i != 0) {
            z = false;
        }
        if (z && this.j == 0) {
            m();
        }
        return z;
    }

    public final java.io.File r(W50.q qVar) {
        java.lang.String name = this.a.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            name = name.substring(0, iLastIndexOf);
        }
        return new java.io.File(this.a.getParentFile(), java.lang.String.valueOf(name) + '.' + qVar.b());
    }

    public final long t(e60.M m) throws java.io.IOException {
        long jD = M().d(m);
        if (jD >= 0) {
            return jD;
        }
        throw new H50.C0260v(m, P50.a.d().r7);
    }

    public java.lang.String toString() {
        return "PackFile [packFileName=" + this.a.getName() + ", length=" + this.a.length() + ", packChecksum=" + e60.M.v0(this.q).Q() + "]";
    }

    public final long u(long j) throws java.io.IOException {
        return J().b(j, this.h - 20);
    }

    public e60.M v(long j) throws java.io.IOException {
        return J().c(j);
    }

    public e60.U w(U50.X0 x0, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        long jD = M().d(abstractC0782b);
        if (0 >= jD || P(jD)) {
            return null;
        }
        return S(x0, jD);
    }

    public synchronized U50.AbstractC0394i0 y() throws java.io.IOException {
        try {
            if (!this.m && !this.o) {
                if (this.t == null) {
                    W50.q qVar = W50.q.g;
                    if (K(qVar)) {
                        try {
                            U50.AbstractC0394i0 abstractC0394i0L = U50.AbstractC0394i0.l(r(qVar), M(), J());
                            if (java.util.Arrays.equals(this.q, abstractC0394i0L.a)) {
                                this.t = abstractC0394i0L;
                            } else {
                                this.o = true;
                            }
                        } catch (java.io.FileNotFoundException unused) {
                            this.o = true;
                            return null;
                        }
                    }
                }
                return this.t;
            }
            return null;
        } finally {
        }
    }

    public byte[] z(U50.X0 x0, long j) throws java.util.zip.DataFormatException, java.io.IOException {
        byte[] bArr = new byte[18];
        x0.v0(this, j, bArr, true);
        return bArr;
    }
}
